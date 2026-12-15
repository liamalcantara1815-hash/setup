# Teclados y Ratones (Fabric, Minecraft 26.3)

Mod de Fabric con teclados y ratones como ítems y bloques.

## Contenido

| Objeto | Qué hace | Receta |
|---|---|---|
| Tecla (`keycap`) | Material base | 1 botón de piedra + 1 pepita de hierro → 4 teclas |
| Teclado (ítem) | Clic derecho = sonido de clic agudo | `KKK` / `KRK` / `III` (K = tecla, R = redstone, I = hierro) |
| Ratón (ítem) | Clic derecho = sonido de clic grave | ` K ` / `IRI` / `III` |
| Teclado (bloque) | Se coloca plano; clic derecho = pulso de redstone de 15 (4 ticks) | Teclado + redstone (sin forma) |
| Ratón (bloque) | Se coloca; clic derecho = pulso de redstone de 15 (20 ticks) | Ratón + redstone (sin forma) |

Todo aparece en la pestaña creativa **Teclados y Ratones**. Idiomas: inglés, español (es_es, es_mx).

## Requisitos

- Java 25
- Gradle 9.x (incluye wrapper: `./gradlew`)
- Minecraft 26.3, Fabric Loader 0.19.5+, Fabric API 0.169.4+26.3

## Compilar

```
./gradlew build
```

El jar queda en `build/libs/teclados-y-ratones-1.0.0.jar`. Cópialo a la carpeta `mods` junto con Fabric API.

Para probar en desarrollo: `./gradlew runClient`.

## Ajustes si la versión cambia

Las versiones están en `gradle.properties`. Si Loom o Gradle piden otra versión, cámbiala ahí
(`loom_version`) y en `gradle/wrapper/gradle-wrapper.properties`.
