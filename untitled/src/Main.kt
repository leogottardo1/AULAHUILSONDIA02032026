

fun calcular(expressao: String): Any {
    val regex = Regex("""^\s*(-?\d+\.?\d*)\s*([\+\-\*/])\s*(-?\d+\.?\d*)\s*$""")
    val match = regex.find(expressao)

    if (match == null) {
        return "Expressão inválida. Use o formato: número operador número (ex: 5 + 7)"
    }

    val (num1Str, operador, num2Str) = match.destructured

    val num1 = num1Str.toDouble()
    val num2 = num2Str.toDouble()

    return when (operador) {
        "+" -> num1 + num2
        "-" -> num1 - num2
        "*" -> num1 * num2
        "/" -> {
            if (num2 == 0.0) {
                "Erro: divisão por zero."
            } else {
                num1 / num2
            }
        }
        else -> "Operador inválido."
    }
}

fun main() {
    while (true) {
        print("Digite a operação (ou 'sair'): ")
        val entrada = readLine()

        if (entrada == null || entrada.lowercase() == "sair") {
            break
        }

        val resultado = calcular(entrada)
        println("Resultado: $resultado")
    }
}