package org.example

/// При использовании данного класса в качестве ключа для HashMap у нас возникает сразу две проблемы
data class Key(val field1: Int, var field2: String) {
    var field3: String? = null
}

fun main() {
    """
        Проблема №1: field2
        field2 помечен, как var -> изменение значения переменной field2 делает ключ "плавающим" (ломает 
        hashCode()/equals() и поиск в HashMap), что приводит к потере данных 

    val map = HashMap<Key, String>()

    val key = Key(1, "A")

    map[key] = "value"

    println(map[key]) // value

    key.field2 = "B"

    println(map[key]) //null
    println(map) //{Key(field1=1, field2=B)=value}
    """.trimIndent()

    """
        Проблема №2: field3
        Так как данное свойство вынесено в тело класса, то оно не участвует в 
        equals()/hashCode() (сравниваются лишь field1 и field2) -> не ломается структура HashMap, однако
        field3 может привести к логической ошибке: создаются два ключа со схожими field1 и field2, но разными
        значениями field3. Проблема заключается в том, что field3 не учитывается при сравнивании двух ключей
        (в HashMap они будут одинаковы). Таким образом, второй ключ просто перезапишет на себя значение
        первого и часть данных потеряется.
        
        
    val map = HashMap<Key, String>()
        
    val key1 = Key(1, "A").apply {field3 = "red"}
    val key2 = Key(1, "A").apply {field3 = "blue"}
    
    map[key1] = "first"
    map[key2] = "second"
 
    println(map.size) //1
    println(map) // {Key(field1=1, field2=A)=second}
        
    """.trimIndent()
}

