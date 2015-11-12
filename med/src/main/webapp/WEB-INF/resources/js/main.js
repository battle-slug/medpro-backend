"use strict";

window.onload = init;

function init() {
  var button = document.getElementById("pesquisar");

  button.onclick = loadResultsFromServer;
}

var Tabs = React.createClass({
  displayName: "Tabs",

  render: function render() {
    return React.createElement(
      "div",
      { className: "tabs" },
      React.createElement(
        "div",
        { id: "clinicswitch", className: "button1" },
        "*Clinics"
      ),
      React.createElement(
        "div",
        { id: "doctorswitch", className: "button2" },
        "*Doctors"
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
      " ",
      doctorNodes,
      " "
    );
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
    );
  }
});

var Speciality = React.createClass({
  displayName: "Speciality",

  render: function render() {
    return React.createElement(
      "span",
      null,
      " ",
      this.props.data
    );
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
        "esperiençia ",
        React.createElement("br", null),
        " ",
        new Date().getFullYear() - this.props.data.startedWorking,
        " anos"
      ),
      React.createElement(
        "div",
        { className: "person-info" },
        React.createElement(
          "h1",
          null,
          " ",
          this.props.data.firstName,
          " ",
          this.props.data.lastName,
          " "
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
          "*Marcar consulta"
        ),
        React.createElement(
          "div",
          { className: "price" },
          React.createElement(
            "span",
            { className: "title" },
            "Preço: "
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
            " Rating "
          ),
          " ",
          React.createElement(
            "span",
            { className: "bal" },
            " ",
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
          " ",
          React.createElement(
            "span",
            { className: "bal" },
            this.props.data.reviews
          )
        )
      ),
      React.createElement(
        "div",
        { className: "break" },
        " "
      )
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
        { className: "clinica",
          width: "200" },
        " Clinica 1 "
      ),
      " ",
      React.createElement(
        "td",
        { className: "endereco",
          width: "200" },
        " Endereço "
      ),
      " ",
      React.createElement(
        "td",
        null,
        " ",
        React.createElement(
          "span",
          { className: "minutes" },
          " 14 min "
        ),
        " á pé "
      ),
      " "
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
        this.props.totalFound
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
    var speciality = document.getElementById("especialidade");
    var specialityName = speciality.options[speciality.selectedIndex].text;
    return React.createElement(
      "div",
      null,
      React.createElement(
        "div",
        { className: "breadcrumbs" },
        React.createElement(
          "a",
          { href: "#" },
          " Home "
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
          { href: "#",
            className: "current" },
          " Andrologia "
        ),
        " "
      ),
      React.createElement(
        "h1",
        null,
        " ",
        specialityName,
        " "
      ),
      " ",
      React.createElement(
        "span",
        null,
        this.props.description
      ),
      React.createElement("hr", null)
    );
  }
});

function Pagination(currentPage, maxPage) {
  var current = currentPage;
  var max = maxPage;
  var pages = [];

  function page(pageText, pageClassName, pageValue) {
    this.pageText = pageText;
    this.pageClassName = pageClassName;
    this.pageValue = pageValue;
  }

  if (maxPage > 1) {

    if (current > 1) {
      pages.push(new page("first", "first", 1));
      pages.push(new page("previous", "prev", current - 1));
    }

    for (var i = current - 3; i < current + 4; i++) {
      if (i > 0 && i <= max && i != current) {
        pages.push(new page(i, "page", i));
      }
      if (i == current) {
        pages.push(new page(i, "current", i));
      }
    }

    if (current < max) {
      pages.push(new page("next", "next", current + 1));
      pages.push(new page("last", "last", max));
    }
  }

  return pages;
}

var PageList = React.createClass({
  displayName: "PageList",

  render: function render() {
    var pageNodes = this.props.data.map(function (page) {
      return React.createElement(Page, { key: page.pageValue + page.pageText, data: page });
    });

    return React.createElement(
      "div",
      { className: "pagination" },
      " ",
      pageNodes,
      " "
    );
  }
});

var Page = React.createClass({
  displayName: "Page",

  render: function render() {
    return React.createElement(
      "a",
      { className: this.props.data.pageClassName },
      this.props.data.pageText
    );
  }
});

function loadResultsFromServer(children, home, page, orderBy) {
  var speciality = document.getElementById("especialidade");
  var specialityId = speciality.options[speciality.selectedIndex].value;
  var region = document.getElementById("location");
  var regionId = region.options[region.selectedIndex].value;
  var children = document.getElementById("forchildren");
  if (children == null) {
    children = false;
  }
  var home = document.getElementById("forhome");
  if (home == null) {
    home = false;
  }
  if (page == null) {
    page = 1;
  }
  if (orderBy == null) {
    orderBy = "rating";
  }

  var newurl = "http://localhost:8080/medpro/api/doctors/speciality/" + specialityId + "/region/" + regionId + "?children=false&home=false&page=" + page + "&orderBy=" + orderBy;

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

var BodyDoctors = React.createClass({
  displayName: "BodyDoctors",

  getInitialState: function getInitialState() {
    return { data: [] };
  },

  render: function render() {
    var pageData = Pagination(this.props.data.currentPage, this.props.data.maxPage);
    return React.createElement(
      "div",
      { className: "main" },
      React.createElement(BreadMedicos, { description: this.props.data.specialityDescription }),
      React.createElement(SummaryMedicos, { totalFound: this.props.data.totalFound }),
      React.createElement(DoctorsList, { data: this.props.data.resultList }),
      React.createElement(PageList, { data: pageData })
    );
  }
});

function search(data) {
  ReactDOM.render(React.createElement(Tabs, null), document.getElementById('tabstarget'));
  ReactDOM.render(React.createElement(BodyDoctors, { data: data }), document.getElementById('body'));
};

