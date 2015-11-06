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

var Body = React.createClass({
  render: function() {
      return (
        <div id="body">
        <div className="main">
          <div className="breadcrumbs">
            <a href="#">Home</a> \ <a href="#">Osmedicos</a> \ <a href="#" className="current">Andrologia</a>
          </div>
          
          <h1>Andrologia</h1>
          <span>Andrologista - um médico, que é responsável para o diagnóstico, tratamento e prevenção de doenças do sistema reprodutivo masculino.<br />
          O foco do trabalho - estudo dos problemas de infertilidade eo desenvolvimento de métodos de intervenção terapêutica.</span>
          
          <hr />
          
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
          
          <hr />
          
          <div className="person">
            <div className="photo">
              <img src="images/test.png" /><br />
              esperiençia<br />
              33 anos
            </div>
            
            <div className="person-info">
              <h1>Tiago Pereira</h1>
              <div className="person-speciality">urologia, cirurgia, andrologia</div>
              
              <div className="person-description">
                Ele é especialista no tratamento, diagnóstico de doenças do aparelho geniturinário no homem, do trato urinário em mulheres.<br />
                Profissionalmente tratar a infertilidade masculina, adenoma de próstata, impotência, disfunção erétil, litíase urinária, e outros.<br />
                Dr. Pereira cirurgia urológica carrega diferentes graus de complexidade.
              </div>
              
              <span className="marcar">* Marcar consulta</span>
              
              <div className="price">
                <span className="title">Preço:</span> <span className="coast">49 €</span>
              </div>
              
              <div className="break"></div>
              
              <table width="100%" cellspacing="0" cellpadding="3">
                <tr>
                  <td className="clinica" width="200">Clinica 1</td>
                  <td className="endereco" width="200">Endereço</td>
                  <td><span className="minutes">14 min</span> á pé</td>
                </tr>
                <tr>
                  <td className="clinica">Clinica 2</td>
                  <td className="endereco">Endereço</td>
                  <td><span className="minutes">18 min</span> á pé</td>
                </tr>
                <tr>
                  <td className="clinica">Clinica 3</td>
                  <td className="endereco">Endereço</td>
                  <td><span className="minutes">5 min</span> de carro</td>
                </tr>
                <tr>
                  <td className="clinica">Clinica 4</td>
                  <td className="endereco">Endereço</td>
                  <td><span className="minutes">15 min</span> de carro</td>
                </tr>
              </table>
              
              <div className="rating">
                <span className="title">Rating</span>
                <span className="bal">9</span>
                <span className="total-bal">/10</span>
              </div>
              
              <div className="avaliacoes">
                <span className="title">Avaliações</span>
                <span className="bal">8</span>
              </div>
              
              
            </div>

            <div className="break"></div>

          </div>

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

          <div className="break"></div>

          <div className="bottom-text">Deixe-nos os seus comentários. Eles permitem-nos tornar o nosso serviço melhor e mais conveniente para si</div>
</div>
        
        <div className="specs">
          <h1>Todas as especialidades</h1>
          <ul>
            <li><a href="">Anatomia Patológica</a></li>
            <li><a href="">Angiografia</a></li>
            <li><a href="">Biópsias</a></li>
            <li><a href="">Cardiologia</a></li>
            <li><a href="">Cardiologia Pediátrica</a></li>
            <li><a href="">Centro de Cirurgia Ambulatória</a></li>
            <li><a href="">Centro Ótico</a></li>
            <li><a href="">Cirurgia Cárdio-Torácica</a></li>
            <li><a href="">Cirurgia Geral</a></li>
            <li><a href="">Cirurgia Maxilo-Facial</a></li>
            <li><a href="">Cirurgia Pediátrica</a></li>
            <li><a href="">Cirurgia Plástica e Reconstrutiva</a></li>
            <li><a href="">Clínica Geral</a></li>
            <li><a href="">Densitometria Óssea</a></li>
            <li><a href="">Dermato-Venereologia</a></li>
            <li><a href="">Doppler</a></li>
            <li><a href="">Ecotomografia</a></li>
            <li><a href="">Endocrinologia</a></li>
            <li><a href="">Estomatologia</a></li>
            <li><a href="">Exames de Otorrinolaringologia</a></li>
            <li><a href="">Ginecologia</a></li>
            <li><a href="">Ginecologia - Obstetrícia</a></li>
            <li><a href="">Hematologia</a></li>
            <li><a href="">Hemodinâmica - Cardiologia Intervenção</a></li>
            <li><a href="">Hospital Privado</a></li>
            <li><a href="">Implantologia</a></li>
            <li><a href="">Imuno - Alergologia</a></li>
            <li><a href="">Imuno - Hemoterapia</a></li>
            <li><a href="">Laboratório de Análises Clínicas</a></li>
            <li><a href="">Mamografia</a></li>
            <li><a href="">Medicina Dentária</a></li>
            <li><a href="">Medicina Física e de Reabilitação</a></li>
            <li><a href="">Medicina Interna</a></li>
            <li><a href="">Medicina Nuclear</a></li>
            <li><a href="">Nefrologia</a></li>
            <li><a href="">Neuro - Cirurgia</a></li>
            <li><a href="">Neurologia</a></li>
            <li><a href="">Neurorradiologia</a></li>
            <li><a href="">Oftalmologia</a></li>
            <li><a href="">Oncologia</a></li>
            <li><a href="">Ortopedia</a></li>
            <li><a href="">Otorrinolaringologia</a></li>
            <li><a href="">Pediatria</a></li>
            <li><a href="">Pedo - Psiquiatria</a></li>
            <li><a href="">Pneumologia</a></li>
            <li><a href="">Próteses e Ortóteses</a></li>
            <li><a href="">Psicologia</a></li>
            <li><a href="">Psiquiatria</a></li>
            <li><a href="">Quimioterapia</a></li>
            <li><a href="">Radiologia (RX)</a></li>
            <li><a href="">Radioterapia</a></li>
            <li><a href="">Rastreio Pré-Natal</a></li>
            <li><a href="">Ressonância Magnética</a></li>
            <li><a href="">Reumatologia</a></li>
            <li><a href="">Sala de Partos</a></li>
            <li><a href="">Serv. Atendimento Permanente</a></li>
            <li><a href="">Serv. Atendimento Permanente Pediátrico</a></li>
            <li><a href="">Serv. Cárdio - Vasculares</a></li>
            <li><a href="">Serv. Nefrologia</a></li>
            <li><a href="">Serv. Neurofisiologia</a></li>
            <li><a href="">Serv. Urgência</a></li>
            <li><a href="">Serv. Urgência Pediátrica</a></li>
            <li><a href="">Serv. Urologia</a></li>
            <li><a href="">Serv. Especiais de Dermato - Venereologia</a></li>
            <li><a href="">Serv. Especiais de Gastrenterologia</a></li>
            <li><a href="">Serv. Especiais de Imuno-Alergologia</a></li>
            <li><a href="">Serv. Especiais de Oftalmologia</a></li>
            <li><a href="">Serv. Especiais de Ortopedia</a></li>
            <li><a href="">Serv. Especiais de Pneumologia</a></li>
            <li><a href="">Serv. Especiais de Reumatologia</a></li>
            <li><a href="">Serv. Especiais em Cirurgia Vascular</a></li>
            <li><a href="">Serv. Especiais Ginecologia - Obstetrícia</a></li>
            <li><a href="">TAC</a></li>
            <li><a href="">Urologia</a></li>
          </ul>
        </div>
        <div className="break"></div>
      </div>
        );
  }
});


 function search() {
  ReactDOM.render(
    <Tabs />,
    document.getElementById('tabstarget')
  );
  ReactDOM.render(
    <Body />,
    document.getElementById('body')
  );
};
