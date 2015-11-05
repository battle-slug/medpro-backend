// var Clinic = React.createClass({

//   render: function() {
//     return (
//       <div className="clinic">
//         <h2 className="clinicName">
//           {this.props.commercial_name}
//         </h2>
//       </div>
//     );
//   }
// });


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

var Clinic = React.createClass({

  render: function() {
    return (
      <div className="clinic">
        <h2 className="clinicName">
          {this.props.commercial_name}
        </h2>
      </div>
    );
  }
});

var ClinicsBox = React.createClass({
  loadClinicsFromServer: function() {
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
  },
  handleCommentSubmit: function(comment) {
    var comments = this.state.data;
    var newComments = comments.concat([comment]);
    this.setState({data: newComments});
    $.ajax({
      url: this.props.url,
      dataType: 'json',
      type: 'POST',
      data: comment,
      success: function(data) {
        this.setState({data: data});
      }.bind(this),
      error: function(xhr, status, err) {
        console.error(this.props.url, status, err.toString());
      }.bind(this)
    });
  },
  getInitialState: function() {
    return {data: []};
  },
  componentDidMount: function() {
    this.loadClinicsFromServer();
    setInterval(this.loadClinicsFromServer, this.props.pollInterval);
  },
  render: function() {
    return (
      <div className="clinicsBox">
        <h1>Clinics</h1>
        <ClinicList data={this.state.data} />
      </div>
    );
  }
});

var ClinicList = React.createClass({
  render: function() {
    var clinicNodes = this.props.data.map(function(clinic, index) {
      return (
        // `key` is a React-specific concept and is not mandatory for the
        // purpose of this tutorial. if you're curious, see more here:
        // http://facebook.github.io/react/docs/multiple-components.html#dynamic-children
        <Clinic commercial_name={clinic.commercial_name} key={index}>
          {clinic.address}
        </Clinic>
      );
    });
    return (
      <div className="clinicList">
        {clinicNodes}
      </div>
    );
  }
});

ReactDOM.render(
  <ClinicsBox url="/medpro/api/clinics/speciality/2" pollInterval={2000} />,
  document.getElementById('clinics')
);

var renderServer = function (clinics) {
    var data = Java.from(clinics);
    return React.renderToString(
        <ClinicsBox data={clinics} url='/medpro/api/clinics/speciality/2' />
    );
};