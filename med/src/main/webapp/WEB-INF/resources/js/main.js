/**
 * This file provided by Facebook is for non-commercial testing and evaluation
 * purposes only. Facebook reserves all rights not expressly granted.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL
 * FACEBOOK BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER LIABILITY, WHETHER IN AN
 * ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM, OUT OF OR IN CONNECTION
 * WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE SOFTWARE.
 */
  
"use strict";

window.onload = init;

function init() {
  var button = document.getElementById("pesquisar");
  button.onclick = search;
}

"use strict";

var Tabs = React.createClass({
  displayName: "Tabs",

  render: function render() {
    return React.createElement(
      "div",
      { className: "tabs" },
      React.createElement(
        "div",
        { id: "clinicswitch", className: "button1" },
        "* Clinics"
      ),
      React.createElement(
        "div",
        { id: "doctorswitch", className: "button2" },
        "* Doctors"
      ),
      React.createElement(
        "span",
        { className: "text" },
        "Find your clinic or doctor"
      ),
      React.createElement("span", { className: "arrows" }),
      React.createElement(
        "span",
        { className: "text" },
        "Schedule your appointment online"
      )
    );
  }
});

var Body = React.createClass({
  displayName: "Body",

  render: function render() {
    return React.createElement(
      "div",
      { id: "body" },
      React.createElement(
        "div",
        { className: "main" },
        React.createElement(
          "div",
          { className: "breadcrumbs" },
          React.createElement(
            "a",
            { href: "#" },
            "Home"
          ),
          " \\ ",
          React.createElement(
            "a",
            { href: "#" },
            "Osmedicos"
          ),
          " \\ ",
          React.createElement(
            "a",
            { href: "#", className: "current" },
            "Andrologia"
          )
        ),
        React.createElement(
          "h1",
          null,
          "Andrologia"
        ),
        React.createElement(
          "span",
          null,
          "Andrologista - um médico, que é responsável para o diagnóstico, tratamento e prevenção de doenças do sistema reprodutivo masculino.",
          React.createElement("br", null),
          "O foco do trabalho - estudo dos problemas de infertilidade eo desenvolvimento de métodos de intervenção terapêutica."
        ),
        React.createElement("hr", null),
        React.createElement(
          "div",
          { className: "summary" },
          React.createElement(
            "span",
            { className: "total-medicos" },
            "108"
          ),
          " ",
          React.createElement(
            "span",
            { className: "title-medicos" },
            "médicos"
          ),
          React.createElement(
            "span",
            { className: "ordenar" },
            React.createElement(
              "b",
              null,
              "Ordenar par:"
            ),
            "    ",
            React.createElement(
              "u",
              null,
              "Avaliações"
            ),
            "    ",
            React.createElement(
              "u",
              null,
              "Rating"
            ),
            "    ",
            React.createElement(
              "u",
              null,
              "Preço"
            )
          ),
          React.createElement(
            "span",
            { className: "atendimento" },
            "Atendimento ao domicílio",
            React.createElement("input", { type: "checkbox" }),
            "Para crianças",
            React.createElement("input", { type: "checkbox" })
          )
        ),
        React.createElement("hr", null),
        React.createElement(
          "div",
          { className: "person" },
          React.createElement(
            "div",
            { className: "photo" },
            React.createElement("img", { src: "images/test.png" }),
            React.createElement("br", null),
            "esperiençia",
            React.createElement("br", null),
            "33 anos"
          ),
          React.createElement(
            "div",
            { className: "person-info" },
            React.createElement(
              "h1",
              null,
              "Tiago Pereira"
            ),
            React.createElement(
              "div",
              { className: "person-speciality" },
              "urologia, cirurgia, andrologia"
            ),
            React.createElement(
              "div",
              { className: "person-description" },
              "Ele é especialista no tratamento, diagnóstico de doenças do aparelho geniturinário no homem, do trato urinário em mulheres.",
              React.createElement("br", null),
              "Profissionalmente tratar a infertilidade masculina, adenoma de próstata, impotência, disfunção erétil, litíase urinária, e outros.",
              React.createElement("br", null),
              "Dr. Pereira cirurgia urológica carrega diferentes graus de complexidade."
            ),
            React.createElement(
              "span",
              { className: "marcar" },
              "* Marcar consulta"
            ),
            React.createElement(
              "div",
              { className: "price" },
              React.createElement(
                "span",
                { className: "title" },
                "Preço:"
              ),
              " ",
              React.createElement(
                "span",
                { className: "coast" },
                "49 €"
              )
            ),
            React.createElement("div", { className: "break" }),
            React.createElement(
              "table",
              { width: "100%", cellspacing: "0", cellpadding: "3" },
              React.createElement(
                "tr",
                null,
                React.createElement(
                  "td",
                  { className: "clinica", width: "200" },
                  "Clinica 1"
                ),
                React.createElement(
                  "td",
                  { className: "endereco", width: "200" },
                  "Endereço"
                ),
                React.createElement(
                  "td",
                  null,
                  React.createElement(
                    "span",
                    { className: "minutes" },
                    "14 min"
                  ),
                  " á pé"
                )
              ),
              React.createElement(
                "tr",
                null,
                React.createElement(
                  "td",
                  { className: "clinica" },
                  "Clinica 2"
                ),
                React.createElement(
                  "td",
                  { className: "endereco" },
                  "Endereço"
                ),
                React.createElement(
                  "td",
                  null,
                  React.createElement(
                    "span",
                    { className: "minutes" },
                    "18 min"
                  ),
                  " á pé"
                )
              ),
              React.createElement(
                "tr",
                null,
                React.createElement(
                  "td",
                  { className: "clinica" },
                  "Clinica 3"
                ),
                React.createElement(
                  "td",
                  { className: "endereco" },
                  "Endereço"
                ),
                React.createElement(
                  "td",
                  null,
                  React.createElement(
                    "span",
                    { className: "minutes" },
                    "5 min"
                  ),
                  " de carro"
                )
              ),
              React.createElement(
                "tr",
                null,
                React.createElement(
                  "td",
                  { className: "clinica" },
                  "Clinica 4"
                ),
                React.createElement(
                  "td",
                  { className: "endereco" },
                  "Endereço"
                ),
                React.createElement(
                  "td",
                  null,
                  React.createElement(
                    "span",
                    { className: "minutes" },
                    "15 min"
                  ),
                  " de carro"
                )
              )
            ),
            React.createElement(
              "div",
              { className: "rating" },
              React.createElement(
                "span",
                { className: "title" },
                "Rating"
              ),
              React.createElement(
                "span",
                { className: "bal" },
                "9"
              ),
              React.createElement(
                "span",
                { className: "total-bal" },
                "/10"
              )
            ),
            React.createElement(
              "div",
              { className: "avaliacoes" },
              React.createElement(
                "span",
                { className: "title" },
                "Avaliações"
              ),
              React.createElement(
                "span",
                { className: "bal" },
                "8"
              )
            )
          ),
          React.createElement("div", { className: "break" })
        ),
        React.createElement(
          "div",
          { className: "pagination" },
          React.createElement(
            "a",
            { className: "first" },
            "Primeira página"
          ),
          React.createElement(
            "a",
            { className: "prev" },
            "Página anterior"
          ),
          React.createElement(
            "a",
            { className: "page" },
            "1"
          ),
          "...",
          React.createElement(
            "a",
            { className: "page" },
            "6"
          ),
          React.createElement(
            "a",
            { className: "page" },
            "7"
          ),
          React.createElement(
            "a",
            { className: "page current" },
            "8"
          ),
          React.createElement(
            "a",
            { className: "page" },
            "9"
          ),
          React.createElement(
            "a",
            { className: "page" },
            "10"
          ),
          "...",
          React.createElement(
            "a",
            { className: "page" },
            "12"
          ),
          React.createElement(
            "a",
            { className: "next" },
            "Página seguinte"
          ),
          React.createElement(
            "a",
            { className: "last" },
            "Última página"
          )
        ),
        React.createElement("div", { className: "break" }),
        React.createElement(
          "div",
          { className: "bottom-text" },
          "Deixe-nos os seus comentários. Eles permitem-nos tornar o nosso serviço melhor e mais conveniente para si"
        )
      ),
      React.createElement(
        "div",
        { className: "specs" },
        React.createElement(
          "h1",
          null,
          "Todas as especialidades"
        ),
        React.createElement(
          "ul",
          null,
          React.createElement(
            "li",
            null,
            React.createElement(
              "a",
              { href: "" },
              "Anatomia Patológica"
            )
          ),
          React.createElement(
            "li",
            null,
            React.createElement(
              "a",
              { href: "" },
              "Angiografia"
            )
          ),
          React.createElement(
            "li",
            null,
            React.createElement(
              "a",
              { href: "" },
              "Biópsias"
            )
          ),
          React.createElement(
            "li",
            null,
            React.createElement(
              "a",
              { href: "" },
              "Cardiologia"
            )
          ),
          React.createElement(
            "li",
            null,
            React.createElement(
              "a",
              { href: "" },
              "Cardiologia Pediátrica"
            )
          ),
          React.createElement(
            "li",
            null,
            React.createElement(
              "a",
              { href: "" },
              "Centro de Cirurgia Ambulatória"
            )
          ),
          React.createElement(
            "li",
            null,
            React.createElement(
              "a",
              { href: "" },
              "Centro Ótico"
            )
          ),
          React.createElement(
            "li",
            null,
            React.createElement(
              "a",
              { href: "" },
              "Cirurgia Cárdio-Torácica"
            )
          ),
          React.createElement(
            "li",
            null,
            React.createElement(
              "a",
              { href: "" },
              "Cirurgia Geral"
            )
          ),
          React.createElement(
            "li",
            null,
            React.createElement(
              "a",
              { href: "" },
              "Cirurgia Maxilo-Facial"
            )
          ),
          React.createElement(
            "li",
            null,
            React.createElement(
              "a",
              { href: "" },
              "Cirurgia Pediátrica"
            )
          ),
          React.createElement(
            "li",
            null,
            React.createElement(
              "a",
              { href: "" },
              "Cirurgia Plástica e Reconstrutiva"
            )
          ),
          React.createElement(
            "li",
            null,
            React.createElement(
              "a",
              { href: "" },
              "Clínica Geral"
            )
          ),
          React.createElement(
            "li",
            null,
            React.createElement(
              "a",
              { href: "" },
              "Densitometria Óssea"
            )
          ),
          React.createElement(
            "li",
            null,
            React.createElement(
              "a",
              { href: "" },
              "Dermato-Venereologia"
            )
          ),
          React.createElement(
            "li",
            null,
            React.createElement(
              "a",
              { href: "" },
              "Doppler"
            )
          ),
          React.createElement(
            "li",
            null,
            React.createElement(
              "a",
              { href: "" },
              "Ecotomografia"
            )
          ),
          React.createElement(
            "li",
            null,
            React.createElement(
              "a",
              { href: "" },
              "Endocrinologia"
            )
          ),
          React.createElement(
            "li",
            null,
            React.createElement(
              "a",
              { href: "" },
              "Estomatologia"
            )
          ),
          React.createElement(
            "li",
            null,
            React.createElement(
              "a",
              { href: "" },
              "Exames de Otorrinolaringologia"
            )
          ),
          React.createElement(
            "li",
            null,
            React.createElement(
              "a",
              { href: "" },
              "Ginecologia"
            )
          ),
          React.createElement(
            "li",
            null,
            React.createElement(
              "a",
              { href: "" },
              "Ginecologia - Obstetrícia"
            )
          ),
          React.createElement(
            "li",
            null,
            React.createElement(
              "a",
              { href: "" },
              "Hematologia"
            )
          ),
          React.createElement(
            "li",
            null,
            React.createElement(
              "a",
              { href: "" },
              "Hemodinâmica - Cardiologia Intervenção"
            )
          ),
          React.createElement(
            "li",
            null,
            React.createElement(
              "a",
              { href: "" },
              "Hospital Privado"
            )
          ),
          React.createElement(
            "li",
            null,
            React.createElement(
              "a",
              { href: "" },
              "Implantologia"
            )
          ),
          React.createElement(
            "li",
            null,
            React.createElement(
              "a",
              { href: "" },
              "Imuno - Alergologia"
            )
          ),
          React.createElement(
            "li",
            null,
            React.createElement(
              "a",
              { href: "" },
              "Imuno - Hemoterapia"
            )
          ),
          React.createElement(
            "li",
            null,
            React.createElement(
              "a",
              { href: "" },
              "Laboratório de Análises Clínicas"
            )
          ),
          React.createElement(
            "li",
            null,
            React.createElement(
              "a",
              { href: "" },
              "Mamografia"
            )
          ),
          React.createElement(
            "li",
            null,
            React.createElement(
              "a",
              { href: "" },
              "Medicina Dentária"
            )
          ),
          React.createElement(
            "li",
            null,
            React.createElement(
              "a",
              { href: "" },
              "Medicina Física e de Reabilitação"
            )
          ),
          React.createElement(
            "li",
            null,
            React.createElement(
              "a",
              { href: "" },
              "Medicina Interna"
            )
          ),
          React.createElement(
            "li",
            null,
            React.createElement(
              "a",
              { href: "" },
              "Medicina Nuclear"
            )
          ),
          React.createElement(
            "li",
            null,
            React.createElement(
              "a",
              { href: "" },
              "Nefrologia"
            )
          ),
          React.createElement(
            "li",
            null,
            React.createElement(
              "a",
              { href: "" },
              "Neuro - Cirurgia"
            )
          ),
          React.createElement(
            "li",
            null,
            React.createElement(
              "a",
              { href: "" },
              "Neurologia"
            )
          ),
          React.createElement(
            "li",
            null,
            React.createElement(
              "a",
              { href: "" },
              "Neurorradiologia"
            )
          ),
          React.createElement(
            "li",
            null,
            React.createElement(
              "a",
              { href: "" },
              "Oftalmologia"
            )
          ),
          React.createElement(
            "li",
            null,
            React.createElement(
              "a",
              { href: "" },
              "Oncologia"
            )
          ),
          React.createElement(
            "li",
            null,
            React.createElement(
              "a",
              { href: "" },
              "Ortopedia"
            )
          ),
          React.createElement(
            "li",
            null,
            React.createElement(
              "a",
              { href: "" },
              "Otorrinolaringologia"
            )
          ),
          React.createElement(
            "li",
            null,
            React.createElement(
              "a",
              { href: "" },
              "Pediatria"
            )
          ),
          React.createElement(
            "li",
            null,
            React.createElement(
              "a",
              { href: "" },
              "Pedo - Psiquiatria"
            )
          ),
          React.createElement(
            "li",
            null,
            React.createElement(
              "a",
              { href: "" },
              "Pneumologia"
            )
          ),
          React.createElement(
            "li",
            null,
            React.createElement(
              "a",
              { href: "" },
              "Próteses e Ortóteses"
            )
          ),
          React.createElement(
            "li",
            null,
            React.createElement(
              "a",
              { href: "" },
              "Psicologia"
            )
          ),
          React.createElement(
            "li",
            null,
            React.createElement(
              "a",
              { href: "" },
              "Psiquiatria"
            )
          ),
          React.createElement(
            "li",
            null,
            React.createElement(
              "a",
              { href: "" },
              "Quimioterapia"
            )
          ),
          React.createElement(
            "li",
            null,
            React.createElement(
              "a",
              { href: "" },
              "Radiologia (RX)"
            )
          ),
          React.createElement(
            "li",
            null,
            React.createElement(
              "a",
              { href: "" },
              "Radioterapia"
            )
          ),
          React.createElement(
            "li",
            null,
            React.createElement(
              "a",
              { href: "" },
              "Rastreio Pré-Natal"
            )
          ),
          React.createElement(
            "li",
            null,
            React.createElement(
              "a",
              { href: "" },
              "Ressonância Magnética"
            )
          ),
          React.createElement(
            "li",
            null,
            React.createElement(
              "a",
              { href: "" },
              "Reumatologia"
            )
          ),
          React.createElement(
            "li",
            null,
            React.createElement(
              "a",
              { href: "" },
              "Sala de Partos"
            )
          ),
          React.createElement(
            "li",
            null,
            React.createElement(
              "a",
              { href: "" },
              "Serv. Atendimento Permanente"
            )
          ),
          React.createElement(
            "li",
            null,
            React.createElement(
              "a",
              { href: "" },
              "Serv. Atendimento Permanente Pediátrico"
            )
          ),
          React.createElement(
            "li",
            null,
            React.createElement(
              "a",
              { href: "" },
              "Serv. Cárdio - Vasculares"
            )
          ),
          React.createElement(
            "li",
            null,
            React.createElement(
              "a",
              { href: "" },
              "Serv. Nefrologia"
            )
          ),
          React.createElement(
            "li",
            null,
            React.createElement(
              "a",
              { href: "" },
              "Serv. Neurofisiologia"
            )
          ),
          React.createElement(
            "li",
            null,
            React.createElement(
              "a",
              { href: "" },
              "Serv. Urgência"
            )
          ),
          React.createElement(
            "li",
            null,
            React.createElement(
              "a",
              { href: "" },
              "Serv. Urgência Pediátrica"
            )
          ),
          React.createElement(
            "li",
            null,
            React.createElement(
              "a",
              { href: "" },
              "Serv. Urologia"
            )
          ),
          React.createElement(
            "li",
            null,
            React.createElement(
              "a",
              { href: "" },
              "Serv. Especiais de Dermato - Venereologia"
            )
          ),
          React.createElement(
            "li",
            null,
            React.createElement(
              "a",
              { href: "" },
              "Serv. Especiais de Gastrenterologia"
            )
          ),
          React.createElement(
            "li",
            null,
            React.createElement(
              "a",
              { href: "" },
              "Serv. Especiais de Imuno-Alergologia"
            )
          ),
          React.createElement(
            "li",
            null,
            React.createElement(
              "a",
              { href: "" },
              "Serv. Especiais de Oftalmologia"
            )
          ),
          React.createElement(
            "li",
            null,
            React.createElement(
              "a",
              { href: "" },
              "Serv. Especiais de Ortopedia"
            )
          ),
          React.createElement(
            "li",
            null,
            React.createElement(
              "a",
              { href: "" },
              "Serv. Especiais de Pneumologia"
            )
          ),
          React.createElement(
            "li",
            null,
            React.createElement(
              "a",
              { href: "" },
              "Serv. Especiais de Reumatologia"
            )
          ),
          React.createElement(
            "li",
            null,
            React.createElement(
              "a",
              { href: "" },
              "Serv. Especiais em Cirurgia Vascular"
            )
          ),
          React.createElement(
            "li",
            null,
            React.createElement(
              "a",
              { href: "" },
              "Serv. Especiais Ginecologia - Obstetrícia"
            )
          ),
          React.createElement(
            "li",
            null,
            React.createElement(
              "a",
              { href: "" },
              "TAC"
            )
          ),
          React.createElement(
            "li",
            null,
            React.createElement(
              "a",
              { href: "" },
              "Urologia"
            )
          )
        )
      ),
      React.createElement("div", { className: "break" })
    );
  }
});

function search() {
  ReactDOM.render(React.createElement(Tabs, null), document.getElementById('tabstarget'));
  ReactDOM.render(React.createElement(Body, null), document.getElementById('body'));
};

