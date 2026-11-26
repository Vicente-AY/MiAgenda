package com.example.miagenda.UI

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import android.widget.ToggleButton
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.core.net.toUri
import androidx.core.content.edit
import androidx.core.widget.doOnTextChanged
import com.example.miagenda.R
import com.example.miagenda.UI.theme.CabeceraAgenda
import com.example.miagenda.UI.theme.CabeceraAgendaPreview
import com.example.miagenda.UI.theme.MiAgendaTheme
import com.example.miagenda.data.RepositoryProvider
import com.example.miagenda.model.Contacto

class MainActivity : AppCompatActivity() {

    private lateinit var adapter: ContactoAdapter
    private val totalContactosState = mutableStateOf(0)

    private val launcherForumlario = registerForActivityResult(ActivityResultContracts.StartActivityForResult()){
        resultado ->
            if(resultado.resultCode == RESULT_OK){
                val datos = resultado.data;

                if(datos != null){
                    val id = datos.getStringExtra("id") ?: "";
                    val nombre = datos.getStringExtra("nombre") ?: "";
                    val telefono = datos.getStringExtra("telefono") ?: "";
                    val email = datos.getStringExtra("email");
                    val favorito = datos.getBooleanExtra("favorito", false);
                    val categoria = datos.getStringExtra("categoria") ?: "";
                    val notas = datos.getStringExtra("notas");
                    val cumple = datos.getStringExtra("cumple")

                    val contacto =
                        Contacto(id, nombre, telefono, email, favorito, categoria, notas, cumple);

                    RepositoryProvider.get(this).guardar(contacto, {

                        if(id.isEmpty()){

                            getSharedPreferences("miagendaprefs", MODE_PRIVATE).edit {
                                putString("ultimoContacto", nombre)
                            }

                        }

                        mostrarUltimoContacto();
                        refrescarLista();
                        actualizarContador();
                    },
                    { error ->
                        Toast.makeText(this, error, Toast.LENGTH_LONG).show();
                    }
                );
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        Log.d("MiAgenda", "MainActivity: onCreate")

        val composeHeader = findViewById<ComposeView>(R.id.composeHeader);

        composeHeader.setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed);

        composeHeader.setContent {
            MiAgendaTheme{
                CabeceraAgenda(
                    totalContactosState.value
                );
            }
        }

        val recycler = findViewById<RecyclerView>(R.id.recyclerContacts);
        recycler.layoutManager = LinearLayoutManager(this);

        adapter = crearAdapter();

        refrescarLista();

        recycler.adapter = adapter;

        val btnOpciones = findViewById<Button>(R.id.options);
        btnOpciones.setOnClickListener {

            val intent = Intent(this, AjustesActivity::class.java);
            startActivity(intent);

        }

        val btnAñadir = findViewById<Button>(R.id.addContact);

        btnAñadir.setOnClickListener {

            val intent = Intent(this, ContactoFormActivity::class.java);
            launcherForumlario.launch(intent);
        }

        actualizarContador();

        val soloFavoritos = findViewById<ToggleButton>(R.id.only_favourites);

        soloFavoritos.setOnCheckedChangeListener { _, _ ->

            refrescarLista();
        }

        val btnBuscar = findViewById<Button>(R.id.search_button);
        btnBuscar.setOnClickListener {

            refrescarLista();

        }

        val searchInput = findViewById<EditText>(R.id.search_input);

        searchInput.doOnTextChanged { _, _, _, _ ->

            refrescarLista();

        }

        searchInput.onFocusChangeListener = View.OnFocusChangeListener { _, hasFocus ->

            if(hasFocus){

                searchInput.text.clear();

            }

        }

        mostrarUltimoContacto();

    }

    private fun obtenerTodos(): Int {

        var totalContactos: Int = 0;

        RepositoryProvider.get(this).obtenerTodos(
            onOk = { lista ->
                totalContactos = lista.size;
            },
            onError = { error ->
                Toast.makeText(this, error, Toast.LENGTH_LONG).show();
                totalContactos = 0;
            }
        )

        return totalContactos;

    }

    private fun crearAdapter(): ContactoAdapter{
        return ContactoAdapter(
            emptyList(),
            { contacto ->
                Log.d("MiAgenda", "Iniciando Llamada")
                realizarLlamada(contacto);

            },
            {contacto ->
                Log.d("MiAgenda", "MainActivity: Mostrar Menú Contextual")
                mostarMenuContextual(contacto);
            });
    }

    private fun realizarLlamada(contacto: Contacto){

        val intent = Intent(Intent.ACTION_DIAL)
        intent.data = "tel:${contacto.phone}".toUri()

        startActivity(intent);
    }

    private fun actualizarContador(){

        val progressBar = findViewById<ProgressBar>(R.id.loading);

        progressBar.visibility = View.VISIBLE;

        RepositoryProvider.get(this).obtenerTodos(onOk = { lista ->

            progressBar.visibility = View.GONE;
            val total = lista.size
            findViewById<TextView>(R.id.contacts_count).text = total.toString()
            totalContactosState.value = total;

        },
            {mensaje ->
                progressBar.visibility = View.GONE;
                Log.e("MiAgenda", "Error al actualizar contador: $mensaje")

            });

    }

    private fun refrescarLista(){

        val settings = getSharedPreferences("settings", MODE_PRIVATE);
        val sortMode = settings.getString("settings_order", "")

        val soloFavoritos = findViewById<ToggleButton>(R.id.only_favourites);
        val busqueda = findViewById<EditText>(R.id.search_input).text.toString().trim();

        val progressBar = findViewById<ProgressBar>(R.id.loading);
        progressBar.visibility = View.VISIBLE;

        var lista = emptyList<Contacto>();

        if(busqueda.isEmpty()) {

            RepositoryProvider.get(this).obtenerTodos(
                onOk = { listaCompleta ->

                    progressBar.visibility = View.GONE;
                    lista = listaCompleta

                },
                onError = { error ->
                    progressBar.visibility = View.GONE;
                    Log.e("MiAgenda", "Error al refrescar lista: $error")
                    Toast.makeText(this, error, Toast.LENGTH_LONG).show()
                }
            );

        }
        else{

            RepositoryProvider.get(this).buscar(
                busqueda,
                onOk = { listaCompleta ->

                    progressBar.visibility = View.GONE;
                    lista = listaCompleta;

                },
                onError = { error ->
                    progressBar.visibility = View.GONE;
                    Log.e("MiAgenda", "Error al refrescar lista: $error")
                    Toast.makeText(this, error, Toast.LENGTH_LONG).show()
                }
            );

        }

        if(soloFavoritos.isChecked){

            lista.filter { it.favorite }

        }

        if(sortMode == "Nombre"){
            lista = lista.sortedBy { it.name.lowercase() }
        }
        else if(sortMode == "Categoria"){
            lista = lista.sortedBy { it.category.lowercase() }
        }

        adapter.actualizar(lista);

    }

    private fun mostrarUltimoContacto(){

        val prefs = getSharedPreferences("miagendaprefs", MODE_PRIVATE);

        val nombre = prefs.getString("ultimoContacto", null);

        findViewById<TextView>(R.id.lastContact).text = nombre ?: getString(R.string.no_last_contact);

    }

    private fun mostarMenuContextual(contacto: Contacto) {
        Log.d("MiAgenda", "MainActivity: Mostrando Menú Contextual")
        var items = resources.getStringArray(R.array.menu_items)

        AlertDialog.Builder(this).setItems(items) { _, which ->
            when (which) {
                0 -> vistaDetalles(contacto);
                1 -> modificarContacto(contacto);
                2 -> confirmarEliminarContacto(contacto);
            }
        }
        .show();
    }

    private fun confirmarEliminarContacto(contacto: Contacto){

        val settings = getSharedPreferences("settings", MODE_PRIVATE);
        val mostrarCuadro = settings.getBoolean("settings_remove", true)

        if(mostrarCuadro) {
            AlertDialog.Builder(this)
                .setMessage(getString(R.string.delete_message_alert) + " " + contacto.name + "?")
                .setPositiveButton(R.string.btn_delete) { _, _ ->
                    eliminarContacto(contacto)
                }
                .setNegativeButton(R.string.cancel, null)
                .show();
        }
        else{
            eliminarContacto(contacto);
        }
    }

    private fun eliminarContacto(contacto: Contacto){

        RepositoryProvider.get(this).eliminar(
            contacto.id,
            onOk = {
                refrescarLista()
                actualizarContador()
            },
            onError = { error ->
                Toast.makeText(this, error, Toast.LENGTH_SHORT).show()
            }
        )

    }

    private fun modificarContacto(contacto: Contacto) {

        val intent = Intent(this, ContactoFormActivity::class.java)
        intent.putExtra("id", contacto.id)
        intent.putExtra("nombre", contacto.name)
        intent.putExtra("telefono", contacto.phone)
        intent.putExtra("email", contacto.email)
        intent.putExtra("favorito", contacto.favorite)
        intent.putExtra("categoria", contacto.category)
        intent.putExtra("notas", contacto.notes)
        intent.putExtra("cumple", contacto.birthdate)

        launcherForumlario.launch(intent)

    }

    private fun vistaDetalles(contacto: Contacto){

        val intent = Intent(this, ContactoDetalleActivity::class.java)
        intent.putExtra("id", contacto.id)
        intent.putExtra("nombre", contacto.name)
        intent.putExtra("telefono", contacto.phone)
        intent.putExtra("email", contacto.email)
        intent.putExtra("favorito", contacto.favorite)
        intent.putExtra("categoria", contacto.category)
        intent.putExtra("notas", contacto.notes)
        intent.putExtra("cumple", contacto.birthdate)

        startActivity(intent);

    }

    override fun onStart() { super.onStart(); Log.d("MiAgenda", "MainActivity: onStart") }
    override fun onResume() {
        super.onResume(); Log.d("MiAgenda", "MainActivity: onResume")
        refrescarLista();
        actualizarContador();
    }
    override fun onPause() { super.onPause(); Log.d("MiAgenda", "MainActivity: onPause") }
    override fun onStop() { super.onStop(); Log.d("MiAgenda", "MainActivity: onStop") }
    override fun onDestroy() { super.onDestroy(); Log.d("MiAgenda", "MainActivity: onDestroy") }
}