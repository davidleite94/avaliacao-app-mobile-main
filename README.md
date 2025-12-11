# Desenvolvedores

- David Luiz Pereira Leite
- Ian Anderson dos Santos Melchor

---

# Login App Avaliação – Programação para Dispositivos Móveis

Aplicativo Android desenvolvido como parte de uma avaliação da disciplina Programação para Dispositivos Móveis.  
O objetivo é implementar um fluxo simples de login com validação de campos e navegação para uma tela Home, seguindo o layout e as diretrizes fornecidas em PDF e nos PNGs de referência.

---

## Funcionalidades

- Tela de Login para inserção de e-mail e senha, com validação dos campos e resposta visual para alteração das credenciais pelo usuário em caso de erro.
- Tela Home acessível somente após login bem-sucedido.

---

## Tecnologias Utilizadas

- Linguagem: Kotlin
- SDK: Android
- Arquitetura básica: `Activity` + `ViewBinding`
- Bibliotecas principais:
  - AndroidX (AppCompat, Core KTX, ConstraintLayout)
  - Material Components (`com.google.android.material`)
- Validação de e-mail: `android.util.Patterns.EMAIL_ADDRESS`

---

## Estrutura Principal de Código

- `ui/login/LoginActivity.kt`
  - Implementa o fluxo de login.
  - Faz a validação dos campos em tempo real.
  - Atualiza o estado (cor e habilitação) do botão “Entrar”.
  - Navega para a `HomeActivity` quando o login é bem-sucedido.

- `ui/home/HomeActivity.kt`
  - Exibe a tela Home após o login.
  - Utiliza `ViewBinding` para acesso aos componentes de layout.

---

## Como Executar o Projeto

1. Clonar o repositório ou importar o projeto no Android Studio.
2. Sincronizar o Gradle.
3. Conectar um dispositivo físico ou iniciar um emulador.
4. Executar o app usando o botão Run do Android Studio.

Não há necessidade de configurar backend ou banco de dados, pois a validação é feita localmente, apenas com base nas regras de e-mail e senha.

---
