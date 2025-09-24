import kotlin.random.Random
import kotlin.concurrent.thread

object LabirintoCriador {
    fun criarLabirinto(tamanho: Int): Array<Array<Char>> {
        val labirinto = Array(tamanho) { Array(tamanho) { ' ' } }

        for (i in 0 until tamanho) {
            for (j in 0 until tamanho) {
                // Parede nas bordas e 20% de chance no interior
                if (i == 0 || j == 0 || i == tamanho - 1 || j == tamanho - 1 || Random.nextDouble() < 0.2) {
                    labirinto[i][j] = '#'
                }
            }
        }


        labirinto[1][0] = 'E'
        labirinto[1][1] = ' '
        labirinto[tamanho - 2][tamanho - 1] = 'S'

        return labirinto
    }
}

// Função para imprimir o labirinto com o jogador '*'
fun imprimirLabirinto(labirinto: Array<Array<Char>>, jogadorX: Int, jogadorY: Int) {
    for (i in labirinto.indices) {
        for (j in labirinto[i].indices) {
            if (i == jogadorX && j == jogadorY) {
                print("* ")
            } else {
                print("${labirinto[i][j]} ")
            }
        }
        println()
    }
}

// Função para movimentar o jogador baseado no comando
fun movimentarJogador(labirinto: Array<Array<Char>>, posX: Int, posY: Int): Pair<Int, Int> {
    println("Digite o comando (W - cima, A - esquerda, S - baixo, D - direita):")
    val comando = readLine()?.uppercase()

    return when (comando) {
        "W" -> if (posX > 0 && labirinto[posX - 1][posY] != '#') posX - 1 to posY else posX to posY
        "A" -> if (posY > 0 && labirinto[posX][posY - 1] != '#') posX to posY - 1 else posX to posY
        "S" -> if (posX < labirinto.size - 1 && labirinto[posX + 1][posY] != '#') posX + 1 to posY else posX to posY
        "D" -> if (posY < labirinto[0].size - 1 && labirinto[posX][posY + 1] != '#') posX to posY + 1 else posX to posY
        else -> posX to posY
    }
}

// Função principal que controla o jogo
fun jogar() {
    val maxMapas = 5
    var mapaAtual = 1
    val tempoInicial = System.currentTimeMillis()

    while (mapaAtual <= maxMapas) {
        println("\n=== Mapa $mapaAtual ===\n")
        val tamanho = 10 + mapaAtual * 2
        val labirinto = LabirintoCriador.criarLabirinto(tamanho)

        var jogadorX = 1
        var jogadorY = 1
        var saiu = false

        while (!saiu) {
            imprimirLabirinto(labirinto, jogadorX, jogadorY)
            val (novoX, novoY) = movimentarJogador(labirinto, jogadorX, jogadorY)
            jogadorX = novoX
            jogadorY = novoY

            if (labirinto[jogadorX][jogadorY] == 'S') {
                println("Você encontrou a saída do mapa $mapaAtual!\n")
                saiu = true
            }
        }

        mapaAtual++
    }

    val tempoFinal = System.currentTimeMillis()
    val duracaoSegundos = (tempoFinal - tempoInicial) / 1000
    println("🎉 Parabéns! Você completou todos os mapas em $duracaoSegundos segundos!")
}

fun main() {
    thread(start = true) {
        jogar()
    }
}
