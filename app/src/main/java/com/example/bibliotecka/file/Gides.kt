package com.example.bibliotecka.file

data class Gides(
    var name: String,
    var date: String,
    var description: String
)

var gidesList = listOf<Gides>(
    Gides("Урал конкурс", "24.12.2008", "desc1"),
    Gides("Новосибирск","12.08.2018", "desc2"),
    Gides("Камень","12.07.2018", "desc1")


)

