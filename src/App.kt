//fun task1() {
//    println()
//    val favoriteGame = "The Witcher 3"
//    val favoriteNumber = 7
//    val piValue = 3.14159
//    val favoriteLetter = 'K'
//    println("Моя любимая игра: $favoriteGame")
//    println("Моя любимая цифра: $favoriteNumber")
//    println("Значение числа пи: $piValue")
//    println("Моя любимая буква: $favoriteLetter")
//    println()
//}
//fun task2() {
//    println()
//    val text = "Hello world"
//    val x = 10
//    val y = 20
//    val number: Int = 123
//    println("Исправленные переменные: $text, $x, $y, $number")
//    println()
//}
//
//fun task3() {
//    println()
//    val pi = 3.14
//    val radius = 5
//    val area = pi * radius * radius
//    println("Площадь круга с радиусом $radius: $area")
//    println("Почему результат корректен: потому что Kotlin автоматически преобразует Int в Double при операции с Double")
//    println()
//}
//
//fun task4() {
//    println()
//    print("Введите ваше имя: ")
//    val name = readln()
//    print("Введите ваш год рождения: ")
//    val birthYear = readln().toInt()
//    val currentYear = 2025
//    val age = currentYear - birthYear
//    println("$name, вам $age лет")
//    println()
//}
//
//fun task5() {
//    println()
//    print("Введите первое число: ")
//    val num1 = readln().toDouble()
//    print("Введите второе число: ")
//    val num2 = readln().toDouble()
//    println("$num1 + $num2 = ${num1 + num2}")
//    println("$num1 - $num2 = ${num1 - num2}")
//    println("$num1 * $num2 = ${num1 * num2}")
//    if (num2 != 0.0) {
//        println("$num1 / $num2 = ${num1 / num2}")
//    } else {
//        println("$num1 / $num2 = Ошибка: деление на ноль!")
//    }
//    println()
//}
//
//fun task6() {
//    println()
//    print("Введите трехзначное число: ")
//    val number = readln().toInt()
//    if (number in 100..999) {
//        val digit1 = number / 100
//        val digit2 = (number % 100) / 10
//        val digit3 = number % 10
//        val sum = digit1 + digit2 + digit3
//        println("Сумма цифр числа $number: $digit1 + $digit2 + $digit3 = $sum")
//    } else {
//        println("Ошибка! Введите трехзначное число.")
//    }
//    println()
//}
//fun task7() {
//    println()
//    print("Введите разделитель: ")
//    val separator = readln()
//    print("Введите первую строку: ")
//    val str1 = readln()
//    print("Введите вторую строку: ")
//    val str2 = readln()
//    print("Введите третью строку: ")
//    val str3 = readln()
//    val result = "$str1$separator$str2$separator$str3"
//    println("Результат: $result")
//    println()
//}
//
//fun task8() {
//    println()
//    print("Введите первое число: ")
//    val firstNumber = readln().toInt()
//    val secondNumber = firstNumber + 1
//    val thirdNumber = firstNumber + 2
//    println("Три последовательных числа:")
//    println(firstNumber)
//    println(secondNumber)
//    println(thirdNumber)
//    println()
//}
//
//fun task9() {
//    println()
//    print("Введите трехзначное число: ")
//    val number = readln().toInt()
//    if (number in 100..999) {
//        val digit1 = number / 100
//        val digit2 = (number % 100) / 10
//        val digit3 = number % 10
//        val reversedNumber = digit3 * 100 + digit2 * 10 + digit1
//        println("Исходное число: $number")
//        println("Перевернутое число: $reversedNumber")
//    } else {
//        println("Ошибка! Введите трехзначное число.")
//    }
//    println()
//}
//
//fun task10() {
//    println()
//    print("Введите натуральное число: ")
//    val number = readln().toInt()
//
//    if (number > 0) {
//        val hundreds = (number / 100) % 10
//        println("Число сотен (третья цифра справа) в числе $number: $hundreds")
//    } else {
//        println("Ошибка! Введите натуральное число.")
//    }
//    println()
//}

