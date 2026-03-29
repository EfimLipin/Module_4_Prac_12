package com.example.module_4_prac_12

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import kotlin.random.Random

sealed class FactState {
    data object Idle : FactState()
    data object Loading : FactState()
    data class Success(val fact: String, val emoji: String) : FactState()
}

class MainViewModel : ViewModel() {

    private val _state = MutableStateFlow<FactState>(FactState.Idle)
    val state: StateFlow<FactState> = _state.asStateFlow()

    private val animalFacts = listOf(
        Pair("🦊", "Лисы используют магнитное поле Земли для охоты. Они могут «видеть» магнитное поле и использовать его для точного прыжка на добычу под снегом."),
        Pair("🐙", "У осьминога три сердца: два из них качают кровь к жабрам, а третье — к остальным органам. При плавании сердце, снабжающее органы, перестаёт биться."),
        Pair("🦈", "Акулы существовали ещё до деревьев. Первые акулы появились около 400 миллионов лет назад, а первые деревья — около 350 миллионов лет назад."),
        Pair("🐘", "Слоны — единственные животные, которые не могут прыгать. Зато они могут слышать звуки ногами, улавливая вибрации земли."),
        Pair("🦩", "Фламинго розовые не от рождения. Они становятся розовыми из-за пигментов в пище — креветок и водорослей, богатых каротиноидами."),
        Pair("🦉", "Совы не могут двигать глазами, поэтому вместо этого они поворачивают голову на 270 градусов."),
        Pair("🐬", "Дельфины спят с одним открытым глазом. Одна половина их мозга остаётся активной для дыхания и наблюдения за хищниками."),
        Pair("🦜", "Попугаи дают своим птенцам имена — уникальные звуковые сигналы, которые используются всю жизнь."),
        Pair("🐌", "У улиток около 20 000 зубов. Они расположены на языке-тёрке, которой улитка соскребает пищу."),
        Pair("🦇", "Летучие мыши — единственные млекопитающие, способные по-настоящему летать. Их крылья — это видоизменённые руки с перепонками."),
        Pair("🐨", "Коалы спят до 22 часов в сутки. Эвкалиптовая диета даёт им мало энергии, поэтому они экономят силы."),
        Pair("🦔", "Ежи невосприимчивы к яду змей и скорпионов. Они также могут съесть некоторые ядовитые растения без вреда."),
        Pair("🐝", "Пчёлы могут узнавать человеческие лица. Они используют ту же технику, что и мы — распознавание общей конфигурации черт."),
        Pair("🦋", "Бабочки пробуют еду ногами. У них есть вкусовые рецепторы на лапках."),
        Pair("🐢", "Некоторые черепахи могут дышать через задний проход. Этот процесс называется клоакальным дыханием.")
    )

    fun getRandomFact(): Flow<FactState> = flow {
        emit(FactState.Loading)

        val delayTime = Random.nextLong(1500, 3000)
        delay(delayTime)

        val (emoji, fact) = animalFacts.random()
        emit(FactState.Success(fact, emoji))
    }

    fun loadNewFact() {
        viewModelScope.launch {
            getRandomFact().collect { factState ->
                _state.value = factState
            }
        }
    }
}
