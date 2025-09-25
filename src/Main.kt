fun main() {
    println("Введите строку:")
    val input = readlnOrNull() ?: ""

    if (input.isEmpty()) {
        println("Введена пустая строка")
        return
    }
    val result = StringBuilder()
    var count = 1

    for (i in input.indices) {
        if (i < input.length - 1 && input[i] == input[i + 1]) {
            count++
        } else {
            result.append(input[i])
            if (count > 1) {
                result.append(count)
            }
            count = 1
        }
    }
    println("Результат: $result")
}