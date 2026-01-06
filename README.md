Sistema de Cadastro de Alunos

🎯 Objetivo
Praticar a criação de classes em Java utilizando atributos, métodos, construtores e vetores para manipulação de objetos.
📝 Enunciado
Crie um programa em Java que gerencie o cadastro de alunos de uma turma.
1. Classe Aluno
Atributos:


nome (String)


matricula (String)


nota1 (double)


nota2 (double)


Construtor que receba todos os atributos.


Métodos:


double calcularMedia() → retorna a média das duas notas.


String situacao() → retorna "Aprovado" se média ≥ 7.0, caso contrário "Reprovado".


void exibirInfo() → imprime na tela nome, matrícula, notas, média e situação.


2. Classe Turma
Atributos:


alunos → vetor de até 5 alunos.


quantidade → número atual de alunos cadastrados.


Métodos:


void adicionarAluno(Aluno aluno) → insere um aluno no vetor.


void listarAlunos() → exibe todos os alunos cadastrados.


Aluno buscarPorMatricula(String matricula) → retorna o aluno com a matrícula correspondente (ou null se não encontrado).


3. Classe Principal
No main, faça:


Criar uma turma.


Adicionar pelo menos 3 alunos no vetor.


Listar todos os alunos com suas informações.


Buscar um aluno pela matrícula e exibir suas informações.


📌 Exemplo de Execução
=== Lista de Alunos ===
Nome: Ana | Matrícula: 101 | Média: 8.5 | Situação: Aprovado
Nome: João | Matrícula: 102 | Média: 6.0 | Situação: Reprovado
Nome: Maria | Matrícula: 103 | Média: 9.0 | Situação: Aprovado

=== Buscar Aluno ===
Digite a matrícula: 102
Nome: João | Média: 6.0 | Situação: Reprovado

