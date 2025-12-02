# Conversor de Divisas

Este proyecto es un conversor de divisas que permite convertir cantidades de una divisa a otra. La conversión se realiza mediante una API que proporciona la tasa de conversión actualizada.

## Uso

Para utilizar el conversor, se debe proporcionar una API Key válida y elegir la divisa de origen y destino. Luego, se debe ingresar la cantidad que se desea convertir.

## Ejecución

El proyecto se ejecuta en la clase principal "Conversor.java". La clase "ConvertirDivisas.java" se encarga de realizar la petición a la API y parsear la respuesta para obtener la tasa de conversión.

La clase "Currency.java" se encarga de representar las divisas y la clase "CurrencyLoader.java" se encarga de cargar las divisas desde un archivo JSON.

## Dependencias

* Gson
*java.net.http.HttpClient

## Autor
Jhonatan Petro Ruiz