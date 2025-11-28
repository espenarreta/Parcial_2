def estudianteMasConsistente(estudiantes: List[Estudiante]): Unit = {
  
  val estudiantesValidos = estudiantes.filter(e => e.notas.length >= 3)
  
  if (estudiantesValidos.length == 0) {
    println("No hay estudiantes con suficientes notas.")
    return
  }
  
  var mejorNombre = ""
  var mejorConsistencia = Double.MaxValue
  
  for (e <- estudiantesValidos) {
    
    var max = e.notas(0)
    var min = e.notas(0)

    var i = 0
    while (i < e.notas.length) {
      val nota = e.notas(i)
      if (nota > max) max = nota
      if (nota < min) min = nota
      i = i + 1
    }

    val consistencia = max - min
    
    if (consistencia < mejorConsistencia) {
      mejorConsistencia = consistencia
      mejorNombre = e.nombre
    }
  }
  
  println("El estudiante más consistente es: " + mejorNombre)
  println("Consistencia: " + mejorConsistencia)
}

estudianteMasConsistente(estudiantes)