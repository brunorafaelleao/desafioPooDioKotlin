//
/*formacoes:
-> Possuem nome, nível e conteudos educacionais.
*/
data class Formacao (val nome: String, val nivel: Nivel, var conteudos: List<ConteudoEducacional>) {

    fun matricular(usuario: Usuario) {
        println("O usuário ${usuario.nome} foi matriculado na formação $nome")
    }

    fun nomeFormacao(): String {
    return ("Nome da Formação: $nome, Nível: $nivel")
    }
}


/*Níveis
-> São 3 tipos: BÁSICO, INTERMEDIÁRIO e DIFICL
*/

enum class Nivel {
    BASICO,
    INTERMEDIARIO,
    DIFICIL
}

/*
ConteudosEducacionais
-> Possuem nome e duração
*/
data class ConteudoEducacional (val nome: String, val duracao: Int) {

}

/*Alunos
-> Possui nome e email
-> Metodo de matricular
*/
class Usuario (val nome: String, val email: String) {
    
    
    fun cadastro(user: String,endereco: String): String {
        return ("Nome: $user, Email: $endereco")
    }
}

fun main(){
println("Bem vindo ao sistema basico de formações DIO!")

//1a etapa: Cadastro do usuario
print("Vamos fazer seu cadastro.\n Digite seu nome: ")
val nome = readLine()!!.toString()
print("Digite seu email: ") 
val email = readLine()!!.toString()

val aluno = Usuario(nome,email)
print("Cadastro realizado com sucesso! \n Bem vindo(a) ${aluno.nome}\n")

//2a etapa: Cadastrar conteudos educacionais
val conteudo1 = ConteudoEducacional("Lógica de Programação", 8)
val conteudo2 = ConteudoEducacional("Introdução ao Kotlin", 10) 
val conteudo3 = ConteudoEducacional("Conhecendo o Android Studio", 12)
val conteudo4 = ConteudoEducacional("Primeiro projeto", 8)


//3a etapa: Cadastra a formação
val formacaoAndroid = Formacao("Formação Android Developer", Nivel.BASICO, listOf(conteudo1, conteudo2, conteudo3, conteudo4))


//4a etapa: O usuário pode ver as formações disponíveis e ter a opção de se matricular
println("As formações disponíveis são: \n ${formacaoAndroid.nomeFormacao()} e os conteúdos são: ${formacaoAndroid.conteudos.map { it.nome }}")
println("Deseja se matricular na formação ${formacaoAndroid.nome}? (sim/não)")
val resposta = readLine()!!.toString().lowercase()

if (resposta == "sim") {
    formacaoAndroid.matricular(aluno)
    println("Parabéns ${aluno.nome}, você foi matriculado na formação ${formacaoAndroid.nome}!")
} else {
    println("Tudo bem ${aluno.nome}, esperamos vê-lo novamente em breve!")
}

//fim do programa onde vai exibir se ele se matriculou ou não




}