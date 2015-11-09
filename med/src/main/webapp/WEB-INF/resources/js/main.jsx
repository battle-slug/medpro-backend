var Tabs = React.createClass({
  render: function() {
    return ( 
      <div className="tabs">
          <div id="clinicswitch" className="button1">* Clinics</div>
          <div id="doctorswitch" className="button2">* Doctors</div>
          <span className="text">Find your clinic or doctor</span>
          <span className="arrows"></span>
          <span className="text">Schedule your appointment online</span>
        </div>
    );
  }
});

var DoctorsList = React.createClass({
  render: function() {
	var doctorNodes = this.props.data.map(function (doctor) {
	      return (
	        <Doctor key={doctor.doctor_id} data={doctor}>
	        </Doctor>
	      );
	    });  
	  
	  
    return (
    	<div>
            {doctorNodes}
        </div>
     // <div>
     // <Doctor />
     // <Doctor />
     // </div>
    );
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
  var specNodes = this.props.data.map(function (speciality) {
        return (
          <Speciality key={speciality.speciality_id} data={speciality.specName}>
          </Speciality>
        );
      });  
  specNodes = intersperse(specNodes, ", ");  
    
    return (
      <div className="person-speciality">
            {specNodes}
        </div>
     // <div>
     // <Doctor />
     // <Doctor />
     // </div>
    );
  }
});


var Speciality = React.createClass({
  render: function() { 
    return (
      <span>
            {this.props.data}
      </span>
     // <div>
     // <Doctor />
     // <Doctor />
     // </div>
    );
  }
});



var Doctor = React.createClass({
  render: function() {
    return(
			<div className="person">
			<div className="photo">
				<img className="circular" src={'resources/pics/'+this.props.data.image+'.png'}  /><br />
				esperiençia<br />
				{new Date().getFullYear()-this.props.data.startedWorking} anos
			</div>
			
			<div className="person-info">
				<h1>{this.props.data.firstName} {this.props.data.lastName}</h1>
			
      <SpecialityList data={this.props.data.specialities} />

				
				<div className="person-description">
					{this.props.data.description}
				</div>
				
				<span className="marcar">* Marcar consulta</span>
				
				<div className="price">
					<span className="title">Preço:</span> <span className="coast">{this.props.data.price} €</span>
				</div>
				
				<div className="break"></div>
				
				<table width="100%" cellSpacing="0" cellPadding="3">
					<tbody></tbody>
				</table>
				
				<div className="rating">
					<span className="title">Rating</span>
					<span className="bal">{this.props.data.rating}</span>
					<span className="total-bal">/10</span>
				</div>
				
				<div className="avaliacoes">
					<span className="title">Avaliações</span>
					<span className="bal">{this.props.data.reviews}</span>
				</div>

				
				
				
			</div>

			<div className="break"></div>

		</div>
      );
  }
});

var DoctorClinicsList = React.createClass({
  render: function() {
    return (
      <DoctorClinic />
      );
  }
});

var DoctorClinic = React.createClass({
  render: function() {
    return (

      <tr>
                  <td className="clinica" width="200">Clinica 1</td>
                  <td className="endereco" width="200">Endereço</td>
                  <td><span className="minutes">14 min</span> á pé</td>
                </tr>
      );
  }
});

var SummaryMedicos = React.createClass({
  render: function() {
    return (

          <div className="summary">
            <span className="total-medicos">108</span> <span className="title-medicos">médicos</span>
            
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
    return (
      <div>
        <div className="breadcrumbs">
            <a href="#">Home</a> \ <a href="#">Osmedicos</a> \ <a href="#" className="current">Andrologia</a>
        </div>
          
        <h1>Andrologia</h1>
        <span>Andrologista - um médico, que é responsável para o diagnóstico, tratamento e prevenção de doenças do sistema reprodutivo masculino.<br />
          O foco do trabalho - estudo dos problemas de infertilidade eo desenvolvimento de métodos de intervenção terapêutica.</span>
          
        <hr />
      </div>
    );
  }
});

var Pagination = React.createClass( {
  render: function() {
    return (
      <div className="pagination">
            <a className="first">Primeira página</a>
            <a className="prev">Página anterior</a>
            <a className="page">1</a>
            ...
            <a className="page">6</a>
            <a className="page">7</a>
            <a className="page current">8</a>
            <a className="page">9</a>
            <a className="page">10</a>
            ...
            <a className="page">12</a>
            <a className="next">Página seguinte</a>
            <a className="last">Última página</a>
      </div>
    );
  }
});


  function loadResultsFromServer(url) {
    $.ajax({
      url: this.props.url,
      dataType: 'json',
      cache: false,
      success: function(data) {
        this.setState({data: data});
      }.bind(this),
      error: function(xhr, status, err) {
        console.error(this.props.url, status, err.toString());
      }.bind(this)
    });
  };

var Body = React.createClass({
	
	getInitialState: function() {
	    return {data: []};
	},
	
	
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

  render: function() {
      return (
        <div className="main">
          <BreadMedicos />
          <SummaryMedicos />
          <DoctorsList data={this.state.data} />
          <Pagination />
        </div>
        );
  }
});

function search() {
  var speciality = document.getElementById("especialidade");
  var specialityId = speciality.options[speciality.selectedIndex].value;

  var region = document.getElementById("location");
  var regionId = region.options[region.selectedIndex].value;
  alert(regionId);

  loadResultsFromServer("http://localhost:8080/medpro/api/doctors/speciality/"+specialityId+"/region/"+regionId);

  ReactDOM.render(
    <Tabs />,
    document.getElementById('tabstarget')
  );
  ReactDOM.render(
    <Body />,
    document.getElementById('body')
  );
};

