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

var Clinic = React.createClass({
  displayName: "Clinic",

  render: function render() {
    return React.createElement(
      "div",
      { className: "clinic" },
      React.createElement(
        "h2",
        { className: "clinicName" },
        this.props.commercial_name
      )
    );
  }
});

var ClinicsBox = React.createClass({
  displayName: "ClinicsBox",

  loadClinicsFromServer: function loadClinicsFromServer() {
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
  handleCommentSubmit: function handleCommentSubmit(comment) {
    var comments = this.state.data;
    var newComments = comments.concat([comment]);
    this.setState({ data: newComments });
    $.ajax({
      url: this.props.url,
      dataType: 'json',
      type: 'POST',
      data: comment,
      success: (function (data) {
        this.setState({ data: data });
      }).bind(this),
      error: (function (xhr, status, err) {
        console.error(this.props.url, status, err.toString());
      }).bind(this)
    });
  },
  getInitialState: function getInitialState() {
    return { data: [] };
  },
  componentDidMount: function componentDidMount() {
    this.loadClinicsFromServer();
    setInterval(this.loadClinicsFromServer, this.props.pollInterval);
  },
  render: function render() {
    return React.createElement(
      "div",
      { className: "clinicsBox" },
      React.createElement(
        "h1",
        null,
        "Clinics"
      ),
      React.createElement(ClinicList, { data: this.state.data })
    );
  }
});

var ClinicList = React.createClass({
  displayName: "ClinicList",

  render: function render() {
    var clinicNodes = this.props.data.map(function (clinic, index) {
      return(
        // `key` is a React-specific concept and is not mandatory for the
        // purpose of this tutorial. if you're curious, see more here:
        // http://facebook.github.io/react/docs/multiple-components.html#dynamic-children
        React.createElement(
          Clinic,
          { commercial_name: clinic.commercial_name, key: index },
          clinic.address
        )
      );
    });
    return React.createElement(
      "div",
      { className: "clinicList" },
      clinicNodes
    );
  }
});

ReactDOM.render(React.createElement(ClinicsBox, { url: "/medpro/api/clinics/speciality/2", pollInterval: 2000 }), document.getElementById('clinics'));

var renderServer = function renderServer(clinics) {
  var data = Java.from(clinics);
  return React.renderToString(React.createElement(ClinicsBox, { data: clinics, url: "/medpro/api/clinics/speciality/2" }));
};
