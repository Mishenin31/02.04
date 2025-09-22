//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    println("Введите два числа и операцию (например, 5.0 3.0 +):")
    val input = readLine() ?: return

    val parts = input.split(" ")
    if (parts.size != 3) {
        println("Неверный ввод. Пожалуйста, введите два числа и операцию, разделенные пробелами.")
        return
    }

    val number1 = parts[0].toDoubleOrNull()
    val number2 = parts[1].toDoubleOrNull()
    val operation = parts[2]

    if (number1 == null || number2 == null) {
        println("Ошибка: одно из введенных значений не является числом.")
        return
    }

    val result = when (operation) {
        "+" -> number1 + number2
        "-" -> number1 - number2
        "*" -> number1 * number2
        "/" -> {
            if (number2 == 0.0) {
                println("Ошибка: деление на ноль.")
                return
            }
            number1 / number2
        }
        else -> {
            println("Ошибка: неверный символ операции. Используйте +, -, *, /.")
            return
        }
    }

    println("Результат: $result")
}
