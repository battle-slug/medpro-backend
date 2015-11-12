window.onload = init;

function init() {
  var button = document.getElementById("pesquisar");

  button.onclick = loadResultsFromServer;
}


var Tabs = React.createClass({
  render: function() {
    return ( 
      < div className = "tabs" >
        <div id = "clinicswitch" className="button1">*Clinics</div>
        <div id = "doctorswitch" className="button2">*Doctors</div>
        <span className="text">Find your clinic or doctor</span><span className="arrows"></span><span className="text">Schedule your appointment online</span>
      </div>
    );
  }
});

var DoctorsList = React.createClass({
  render: function() {
    var doctorNodes=this.props.data.map(function(doctor) {
      return ( 
        <Doctor key={doctor.doctor_id} data={doctor}>
        < /Doctor>
      );
    });

    return ( 
      <div> {doctorNodes} </div>);
  }
});


function intersperse(arr, sep) {
  if (arr.length === 0) {
    return [];
  }
  return arr.slice(1).reduce(function(xs, x, i) {
    return xs.concat([sep, x]);
  }, [arr[0]]);
};


var SpecialityList = React.createClass({
  render: function() {
    var specNodes = this.props.data.map(function(speciality) {
      return ( 
        <Speciality key={speciality.speciality_id} data={speciality.specName}>
        < /Speciality>
      );
    });
    specNodes = intersperse(specNodes, ", ");

    return ( 
      <div className="person-speciality">{specNodes}</div>
      );
  }
});


var Speciality = React.createClass({
  render: function() {
    return ( 
      <span> {this.props.data}</span>
      );
  }
});



var Doctor = React.createClass({
  render: function() {
      return ( 
        <div className = "person">
        <div className = "photo">
        <img className = "circular" src = {'resources/pics/' + this.props.data.image + '.png'} /><br />esperiençia <br /> {new Date().getFullYear() - this.props.data.startedWorking} anos</div>

        <div className = "person-info">
        <h1> {this.props.data.firstName} {this.props.data.lastName} < /h1>
        < SpecialityList data = {this.props.data.specialities}/>


        <div className = "person-description">{this.props.data.description}</div>

        <span className = "marcar" >*Marcar consulta</span>

        <div className = "price">
        <span className = "title">Preço: </span> <span className="coast">{this.props.data.price} €</span ></div>

        <div className = "break"></div>

        <table width="100%" cellSpacing="0" cellPadding="3">
          <tbody></tbody>
        </table>

        <div className = "rating">
        <span className = "title"> Rating </span> <span className = "bal"> {this.props.data.rating}</span><span className = "total-bal">/10</span></div>
        <div className = "avaliacoes">
        <span className = "title">Avaliações</span> <span className = "bal">{this.props.data.reviews}</span></div>
    </div>
    <div className = "break"> </div>
    </div>
);
}
});

var DoctorClinicsList = React.createClass({
  render: function() {
    return ( < DoctorClinic / > );
  }
});

var DoctorClinic = React.createClass({
  render: function() {
    return (

      < tr >
      < td className = "clinica"
      width = "200" > Clinica 1 < /td> < td className = "endereco"
      width = "200" > Endereço < /td> < td > < span className = "minutes" > 14 min < /span > á pé < /td > < /tr >
    );
  }
});

var SummaryMedicos = React.createClass({
  render: function() {
    return (
      <div className="summary">
            <span className="total-medicos">{this.props.totalFound}</span> <span className="title-medicos">médicos</span>
            
            <span className="ordenar"><b>Ordenar par:</b> &nbsp;&nbsp;&nbsp;<u>Avaliações</u> &nbsp;&nbsp;&nbsp;<u>Rating</u> &nbsp;&nbsp;&nbsp;<u>Preço</u></span>
            
            <span className="atendimento">
              Atendimento ao domicílio
              <input type="checkbox" />
              Para crianças
              <input type="checkbox" />
            </span>
          </div>
    );
  }
});

var BreadMedicos = React.createClass({

  render: function() {
      var speciality = document.getElementById("especialidade");
      var specialityName = speciality.options[speciality.selectedIndex].text;
    return ( < div >
      < div className = "breadcrumbs" >
      < a href = "#" > Home < /a> \ <a href="#">Osmedicos</a > \ < a href = "#"
      className = "current" > Andrologia < /a> < /div >

      <h1> {specialityName} </h1> <span>{this.props.description}</span>

      <
      hr / >
      < /div>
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

return (pages);

}



var PageList = React.createClass({
    render: function() {
      var pageNodes = this.props.data.map(function(page) {
        return ( 
          <Page key = {page.pageValue+page.pageText} data = {page}>
          < /Page>
        );
      });

      return ( < div className = "pagination" > {
          pageNodes
        } < /div>);
      }
    });

var Page = React.createClass({
    render: function() {
      return (
        <a className={this.props.data.pageClassName}>{this.props.data.pageText}</a>
      );
    }
});



    function loadResultsFromServer(children, home, page, orderBy) {
      var speciality = document.getElementById("especialidade");
      var specialityId = speciality.options[speciality.selectedIndex].value;
      var region = document.getElementById("location");
      var regionId = region.options[region.selectedIndex].value;
      var children = document.getElementById("forchildren");
      if (children==null) {
        children=false;
      }
      var home = document.getElementById("forhome");
      if (home==null) {
        home=false;
      }
      if (page==null) {
        page=1;
      }
      if (orderBy==null) {
        orderBy="rating";
      }

      var newurl = "http://localhost:8080/medpro/api/doctors/speciality/" + specialityId + "/region/" + regionId + "?children=false&home=false&page="+page+"&orderBy="+orderBy;

      $.ajax({
        url: newurl,
        dataType: 'json',
        cache: false,
        success: (function(data) {
          search(data);
        }).bind(this),
        error: (function(xhr, status, err) {
          console.error(this.props.url, status, err.toString());
        }).bind(this)
      });
    };

    var BodyDoctors = React.createClass({
        getInitialState: function() {
          return {data: []};
        },

        render: function() {
          var pageData = Pagination(this.props.data.currentPage, this.props.data.maxPage);
          return ( 
            <div className = "main">
              <BreadMedicos description = {this.props.data.specialityDescription} />
              <SummaryMedicos totalFound = {this.props.data.totalFound} />
              <DoctorsList data = {this.props.data.resultList}/>
              <PageList data = {pageData} />
            </div>
      );
    }
  });

function search(data) {
  ReactDOM.render( <Tabs />, document.getElementById('tabstarget'));
  ReactDOM.render( <BodyDoctors data = {data}/>, document.getElementById('body'));
};

