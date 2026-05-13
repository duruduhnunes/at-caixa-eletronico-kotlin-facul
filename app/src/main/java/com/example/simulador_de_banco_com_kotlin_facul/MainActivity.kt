fun depositar(saldo: Double): Double {
    print("Digite o valor para depósito: ")
    val valor = readLine()?.toDoubleOrNull()
    return if (valor != null && valor > 0) {
        println("Depósito realizado com sucesso!")
        saldo + valor
    } else {
        println("Valor inválido.")
        saldo
    }
}

fun sacar(saldo: Double): Double {
    print("Digite o valor para saque: ")
    val valor = readLine()?.toDoubleOrNull()
    return if (valor != null && valor > 0) {
        if (valor <= saldo) {
            println("Saque realizado com sucesso!")
            saldo - valor
        } else {
            println("Saldo insuficiente.")
            saldo
        }
    } else {
        println("Valor inválido.")
        saldo
    }
}

fun consultarSaldo(saldo: Double) {
    println("Seu saldo atual é: R$ $saldo")
}

fun exibirMenu() {
    println(" CAIXA ELETRÔNICO ")
    println("1 - Depositar")
    println("2 - Sacar")
    println("3 - Consultar saldo")
    println("4 - Sair")
    print("Escolha uma opção: ")
}

fun main() {
    var saldo = 0.0
    var opcao: Int

    do {
        exibirMenu()
        opcao = readLine()?.toIntOrNull() ?: 0

        when (opcao) {
            1 -> saldo = depositar(saldo)
            2 -> saldo = sacar(saldo)
            3 -> consultarSaldo(saldo)
            4 -> println("Encerrando o sistema...")
            else -> println("Opção inválida. Tente novamente.")
        }
    } while (opcao != 4)
}