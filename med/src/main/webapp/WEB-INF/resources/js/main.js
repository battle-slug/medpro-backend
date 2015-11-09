window.onload = init;

function init() {
  var button = document.getElementById("pesquisar");
  button.onclick = loadResultsFromServer;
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

function intersperse(arr, sep) {
  if (arr.length === 0) {
    return [];
  }

  return arr.slice(1).reduce(function (xs, x, i) {
    return xs.concat([sep, x]);
  }, [arr[0]]);
};

var SpecialityList = React.createClass({
  displayName: "SpecialityList",

  render: function render() {
    var specNodes = this.props.data.map(function (speciality) {
      return React.createElement(Speciality, { key: speciality.speciality_id, data: speciality.specName });
    });
    specNodes = intersperse(specNodes, ", ");

    return React.createElement(
      "div",
      { className: "person-speciality" },
      specNodes
    )
    // <div>
    // <Doctor />
    // <Doctor />
    // </div>
    ;
  }
});

var Speciality = React.createClass({
  displayName: "Speciality",

  render: function render() {
    return React.createElement(
      "span",
      null,
      this.props.data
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
        new Date().getFullYear() - this.props.data.startedWorking,
        " anos"
      ),
      React.createElement(
        "div",
        { className: "person-info" },
        React.createElement(
          "h1",
          null,
          this.props.data.firstName,
          " ",
          this.props.data.lastName
        ),
        React.createElement(SpecialityList, { data: this.props.data.specialities }),
        React.createElement(
          "div",
          { className: "person-description" },
          this.props.data.description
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
            this.props.data.price,
            " €"
          )
        ),
        React.createElement("div", { className: "break" }),
        React.createElement(
          "table",
          { width: "100%", cellSpacing: "0", cellPadding: "3" },
          React.createElement("tbody", null)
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
            this.props.data.rating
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
            this.props.data.reviews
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

function loadResultsFromServer() {
	var speciality = document.getElementById("especialidade");
	  var specialityId = speciality.options[speciality.selectedIndex].value;

	  var region = document.getElementById("location");
	  var regionId = region.options[region.selectedIndex].value;
	var newurl = "http://localhost:8080/medpro/api/doctors/speciality/" + specialityId + "/region/" + regionId;
  $.ajax({
    url: newurl,
    dataType: 'json',
    cache: false,
    success: (function (data) {
    	search(data);
    }).bind(this),
    error: (function (xhr, status, err) {
      console.error(this.props.url, status, err.toString());
    }).bind(this)
  });
};

var Body = React.createClass({
  displayName: "Body",

//  getInitialState: function getInitialState() {
//    return { data: [] };
//  },

  // loadResultsFromServer: function() {
  //   $.ajax({
  //     url: this.props.url,
  //     dataType: 'json',
  //     cache: false,
  //     success: function(data) {
  //       this.setState({data: data});
  //     }.bind(this),
  //     error: function(xhr, status, err) {
  //       console.error(this.props.url, status, err.toString());
  //     }.bind(this)
  //   });
  // },

  // componentDidMount: function() {
  //   loadResultsFromServer();
  // },

  render: function render() {
	  console.log(this.props.data);
    return React.createElement(
      "div",
      { className: "main" },
      React.createElement(BreadMedicos, null),
      React.createElement(SummaryMedicos, null),
      
      React.createElement(DoctorsList, { data: this.props.data }),
      React.createElement(Pagination, null)
    );
  }
});

function search(data) {
  ReactDOM.render(React.createElement(Tabs, null), document.getElementById('tabstarget'));
  ReactDOM.render(React.createElement(Body, {data: data}), document.getElementById('body'));
};

