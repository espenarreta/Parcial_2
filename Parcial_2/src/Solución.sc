def estudianteMasConsistente(estudiantes: List[Estudiante]): Unit = {

  // Filtrar los que tengan al menos 3 notas
  val estudiantesValidos = estudiantes.filter(e => e.notas.length >= 3)

  if (estudiantesValidos.length == 0) {
    println("No hay estudiantes con suficientes notas.")
    return
  }

  var mejorNombre = ""
  var mejorConsistencia = Double.MaxValue

  var index = 0
  while (index < estudiantesValidos.length) {

    val e = estudiantesValidos(index)

    // Calcular max y min
    var max = e.notas(0)
    var min = e.notas(0)

    var i = 0
    while (i < e.notas.length) {
      val n = e.notas(i)
      if (n > max) max = n
      if (n < min) min = n
      i = i + 1
    }

    val consistencia = max - min

    // MISMA LÓGICA QUE TU CÓDIGO ORIGINAL
    if (consistencia < mejorConsistencia) {
      mejorConsistencia = consistencia
      mejorNombre = e.nombre
    }

    index = index + 1
  }

  println("El estudiante más consistente es: " + mejorNombre)
  println("Consistencia: " + mejorConsistencia)
}

estudianteMasConsistente(estudiantes)