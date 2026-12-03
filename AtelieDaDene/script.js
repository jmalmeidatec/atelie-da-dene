// botão do menu lateral
const botaoMenu = document.getElementById("botao-menu");
const menuLateral = document.getElementById("menu-lateral");

botaoMenu.addEventListener("click", function () {
  menuLateral.classList.toggle("aberto");
});

// links do menu lateral clicáveis
const linksMenu = menuLateral.querySelectorAll("a");

linksMenu.forEach(function (link) {
  link.addEventListener("click", function () {
    menuLateral.classList.remove("aberto");
  });
});

// valida e envia o cadastro para a API Java
const formCadastro = document.getElementById("form-cadastro");

if (formCadastro) {
  formCadastro.addEventListener("submit", function (event) {
    event.preventDefault();

    const nome = document.getElementById("nome").value.trim();
    const email = document.getElementById("email").value.trim();
    const telefone = document.getElementById("telefone").value.trim();

    if (!nome || !email || !telefone) {
      alert("Preencha nome, e-mail e telefone antes de concluir o cadastro!");
      return;
    }

    const dadosCadastro = { nome, telefone, email };
    console.log("Dados para envio: ", dadosCadastro);

    fetch("http://localhost:8081/api/clientes", {
      method: "POST",
      headers: {
        "Content-Type": "application/json"
      },
      body: JSON.stringify(dadosCadastro)
    })
      .then(async (resposta) => {
        const resultado = await resposta.json();
        if (!resposta.ok) {
          throw new Error(resultado.erro || "Erro ao cadastrar cliente.");
        }
        return resultado;
      })
      .then((resultado) => {
        console.log("Resposta do servidor:", resultado);
        alert(resultado.mensagem || "Cliente cadastrado com sucesso!");
        formCadastro.reset();
      })
      .catch((erro) => {
        console.error("Falha na comunicação com o servidor:", erro);
        alert("Não foi possível concluir o cadastro. Verifique se o servidor Java e o MySQL estão ligados.");
      });
  });
}