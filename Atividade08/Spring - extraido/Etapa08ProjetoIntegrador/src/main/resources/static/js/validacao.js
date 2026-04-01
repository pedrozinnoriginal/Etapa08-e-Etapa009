document.addEventListener("DOMContentLoaded", function () {
    const forms = document.querySelectorAll("form");

    forms.forEach(form => {
        form.addEventListener("submit", function (event) {
            // Se o botão clicado for de pesquisa ou consulta, não valida campos obrigatórios
            const acao = event.submitter ? event.submitter.innerText.toLowerCase() : "";
            if (acao.includes("pesquisar") || acao.includes("consultar")) {
                return; // Sai da função e permite a busca
            }

            const inputs = form.querySelectorAll("input[required]");
            let valido = true;

            inputs.forEach(input => {
                if (input.value.trim() === "") {
                    valido = false;
                    input.style.borderColor = "red";
                } else {
                    input.style.borderColor = "#ccc";
                }
            });

            if (!valido) {
                event.preventDefault();
                alert("Por favor, preencha todos os campos corretamente para salvar.");
            }
        });
    });
});