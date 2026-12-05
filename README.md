[![CI](https://github.com/Vicente-AY/MiAgenda/actions/workflows/ci.yml/badge.svg)](https://github.com/Vicente-AY/MiAgenda/actions/workflows/ci.yml)

# MiAgenda 2.2 CI

## Capturas de pantalla.
<img src="capturas/captrurasCI/mergeTestFallo.png" alt="Merge fallo por test roto a proposito" width="240" />
<img src="capturas/captrurasCI/mergeTestOK.png" alt="Merge OK por correción del test roto" width="240" />

<img src="capturas/captrurasCI/mainTestOK.png" alt="Main Branch ok tras merge con tests" width="240" />
<img src="capturas/captrurasCI/pushDirectoMainFallo.png" alt="Fallo de main tras push directo tras añadirle la protección" width="240" />

## Reproducción en local
docker build -t pmdm-build .
docker run --rm -v "$PWD":/app -w /app \
  pmdm-build sh ./gradlew testDebugUnitTest \
  lintDebug assembleDebug

## Flujo de ramas y trabajo
- Creo ramas independientes de main para cada cambio para luego realizar un merge con main dado que este está protegido a los push directos. El merge solo ocurre cuando pasan los checks de CI. Con versiones etiquetadas como "v*" activamos el job de release que genera la apk 


