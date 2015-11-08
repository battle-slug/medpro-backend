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

var DoctorsList = React.createClass({
  displayName: "DoctorsList",

  render: function render() {
    var doctorNodes = this.props.data.map(function (doctor) {
      return React.createElement(Doctor, { key: doctor.doctor_id, data: doctor });
    });

    return React.createElement(
      "div",
      null,
      doctorNodes
    )
    // <div>
    // <Doctor />
    // <Doctor />
    // </div>
    ;
  }
});

var Doctor = React.createClass({
  displayName: "Doctor",

  render: function render() {
    return React.createElement(
      "div",
      { className: "person" },
      React.createElement(
        "div",
        { className: "photo" },
        React.createElement("img", { className: "circular", src: 'resources/pics/' + this.props.data.image + '.png' }),
        React.createElement("br", null),
        "esperiençia",
        React.createElement("br", null),
        this.props.data.experience,
        " anos"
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
    );
  }
});

var DoctorClinicsList = React.createClass({
  displayName: "DoctorClinicsList",

  render: function render() {
    return React.createElement(DoctorClinic, null);
  }
});

var DoctorClinic = React.createClass({
  displayName: "DoctorClinic",

  render: function render() {
    return React.createElement(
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
    );
  }
});

var SummaryMedicos = React.createClass({
  displayName: "SummaryMedicos",

  render: function render() {
    return React.createElement(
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
    );
  }
});

var BreadMedicos = React.createClass({
  displayName: "BreadMedicos",

  render: function render() {
    return React.createElement(
      "div",
      null,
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
      React.createElement("hr", null)
    );
  }
});

var Pagination = React.createClass({
  displayName: "Pagination",

  render: function render() {
    return React.createElement(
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
    );
  }
});

var Body = React.createClass({
  displayName: "Body",

  getInitialState: function getInitialState() {
    return { data: [] };
  },

  loadResultsFromServer: function loadResultsFromServer() {
    $.ajax({
      url: this.props.url,
      dataType: 'json',
      cache: false,
      success: (function (data) {
        this.setState({ data: data });
      }).bind(this),
      error: (function (xhr, status, err) {
        console.error(this.props.url, status, err.toString());
      }).bind(this)
    });
  },

  componentDidMount: function componentDidMount() {
    this.loadResultsFromServer();
  },

  render: function render() {
    return React.createElement(
      "div",
      { className: "main" },
      React.createElement(BreadMedicos, null),
      React.createElement(SummaryMedicos, null),
      React.createElement(DoctorsList, { data: this.state.data }),
      React.createElement(Pagination, null)
    );
  }
});

function search() {
  ReactDOM.render(React.createElement(Tabs, null), document.getElementById('tabstarget'));
  ReactDOM.render(React.createElement(Body, { url: "http://localhost:8080/medpro/api/doctors/speciality/1/region/1" }), document.getElementById('body'));
};

