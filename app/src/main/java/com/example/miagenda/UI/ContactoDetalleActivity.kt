package com.example.miagenda.UI

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.runtime.mutableStateOf
import androidx.core.net.toUri
import com.example.miagenda.R
import com.example.miagenda.UI.compose.DetalleContactoScreen
import com.example.miagenda.UI.theme.MiAgendaTheme
import com.example.miagenda.data.RepositoryProvider
import com.example.miagenda.model.Contacto
import androidx.activity.compose.setContent

class ContactoDetalleActivity : AppCompatActivity() {

    private var favorito: Boolean = false;
    private val contactoState = mutableStateOf<Contacto?>(null);

    private val launcherEditar = registerForActivityResult(ActivityResultContracts.StartActivityForResult()){
            resultado ->
        if(resultado.resultCode == RESULT_OK){
            val datos = resultado.data;

            if(datos != null){
                val id = datos.getStringExtra("id") ?: "";
                val nombre = datos.getStringExtra("nombre") ?: "";
                val telefono = datos.getStringExtra("telefono") ?: "";
                val email = datos.getStringExtra("email");
                favorito = datos.getBooleanExtra("favorito", false);
                val categoria = datos.getStringExtra("categoria") ?: "";
                val notas = datos.getStringExtra("notas");
                val cumple = datos.getStringExtra("cumple")

                val contacto =
                    Contacto(id, nombre, telefono, email, favorito, categoria, notas, cumple);

                RepositoryProvider.get(this).guardar(contacto, {

                    contactoState.value = contacto;
                    Toast.makeText(this, "Contacto Actualizado", Toast.LENGTH_SHORT).show()

                },
                    { error ->
                        Toast.makeText(this, error, Toast.LENGTH_LONG).show();
                    });
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        Log.d("MiAgenda", "ContactoDetalleActivity: onCreate")

        //id
        val id: String = intent.getStringExtra("id") ?: "";

        //datos
        var nombre = intent.getStringExtra("nombre") ?: "";
        val telefono = intent.getStringExtra("telefono") ?: "";
        val email = intent.getStringExtra("email");
        favorito = intent.getBooleanExtra("favorito", false);
        val categoria = intent.getStringExtra("categoria") ?: "Otros";
        val notas = intent.getStringExtra("notas");
        val cumpleaños = intent.getStringExtra("cumple");

        contactoState.value = Contacto(id, nombre, telefono, email, favorito, categoria, notas, cumpleaños);

        setContent{
            MiAgendaTheme{
                contactoState.value?.let { contacto ->
                    DetalleContactoScreen(
                        contacto = contacto,
                        onLlamarClick = {phone -> realizarLlamada(phone)},
                        onEmailClick = {email -> enviarEmail(email)},
                        onEditarClick = { abrirFormularioEdicion(contacto)},
                        onEliminarClick = { confirmarYEliminar(contacto)},
                        onVolverClick = {finish()}
                    )
                }
            }
        }
    }

    private fun abrirFormularioEdicion(contacto: Contacto){

        val intent = Intent(this, ContactoFormActivity::class.java)
        intent.putExtra("id", contacto.id);
        intent.putExtra("nombre", contacto.name);
        intent.putExtra("telefono", contacto.phone);
        intent.putExtra("email", contacto.email);
        intent.putExtra("favorito", contacto.favorite);
        intent.putExtra("categoria", contacto.category);
        intent.putExtra("notas", contacto.notes);
        intent.putExtra("cumple", contacto.birthdate)

        launcherEditar.launch(intent);

    }

    private fun confirmarYEliminar(contacto: Contacto) {

        val settings = getSharedPreferences("settings", MODE_PRIVATE);
        val mostrarCuadro = settings.getBoolean("settings_remove", true)

        val eliminar: (String) -> Unit = { id ->

            RepositoryProvider.get(this).eliminar(
                id,
                onOk = {
                    Toast.makeText(this, "Contacto eliminado", Toast.LENGTH_SHORT).show();
                    finish();
                },
                onError = { error ->
                    Toast.makeText(this, error, Toast.LENGTH_SHORT).show();
                }
            )
        }

        if (mostrarCuadro) {

            AlertDialog.Builder(this)
                .setMessage(getString(R.string.delete_message_alert) + " " + contacto.name + "?")
                .setPositiveButton(R.string.btn_delete) { _, _ ->
                    eliminar(contacto.id);
                }
                .setNegativeButton(R.string.cancel, null)
                .show();
        }
        else {
            eliminar(contacto.id);
        }
    }

    private fun realizarLlamada(phone: String){

        val intent = Intent(Intent.ACTION_DIAL)
        intent.data = "tel:${phone}".toUri()

        startActivity(intent);
    }

    private fun enviarEmail(email: String){

        val intent = Intent(Intent.ACTION_SENDTO)
        intent.data = "mailto:${email}".toUri()

        startActivity(intent);
    }

    override fun onStart() { super.onStart(); Log.d("MiAgenda", "ContactoDetalleActivity: onStart") }
    override fun onResume() { super.onResume(); Log.d("MiAgenda", "ContactoDetalleActivity: onResume") }
    override fun onPause() { super.onPause(); Log.d("MiAgenda", "ContactoDetalleActivity: onPause") }
    override fun onStop() { super.onStop(); Log.d("MiAgenda", "ContactoDetalleActivity: onStop") }
    override fun onDestroy() { super.onDestroy(); Log.d("MiAgenda", "ContactoDetalleActivity: onDestroy") }

}