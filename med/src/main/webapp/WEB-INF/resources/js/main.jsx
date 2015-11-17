var React = require('react');
var ReactDOM = require('react-dom');
var Router = require('react-router').Router;
var Route = require('react-router').Route;
var Link = require('react-router').Link;
var createBrowserHistory = require('history/lib/createBrowserHistory');
var Select = require('react-select');


var Counters = React.createClass({

    loadCountersFromServer: function () {
        $.ajax({
            url: "/api/counters/",
            dataType: 'json',
            cache: false,
            success: function (data) {
                this.setState({data: data});
            }.bind(this),
            error: function (xhr, status, err) {
                console.error(this.props.url, status, err.toString());
            }.bind(this)
        });
    },

    getInitialState: function () {
        return {data: {}};
    },

    componentDidMount: function () {
        this.loadCountersFromServer();
    },


    render: function () {
        return (
            <div id="top-counters">
                <div className="counter">
                    <div className="count">{this.state.data.quantityOfAppointments}</div>
                    <div className="title">marcaçoes
                        por dia
                    </div>
                </div>
                <div className="counter">
                    <div className="count">{this.state.data.quantityOfClinics}</div>
                    <div className="title">clinicas em
                        base
                    </div>
                </div>
                <div className="counter">
                    <div className="count">{this.state.data.quantityOfDoctors}</div>
                    <div className="title">especialistas
                        em base
                    </div>
                </div>
                <div className="counter">
                    <div className="count">{this.state.data.quantityOfReviews}</div>
                    <div className="title">avaliaçoes</div>
                </div>
            </div>
        );
    }
});

var Header = React.createClass({
    render: function () {
        return (
            <div id="header">
                <a href="" class="search">Pesquisa livre</a>
                <a href="" class="logo"></a>

                <div class="lang">
                    <a href="">EN</a> / <a href="" class="current">PT</a>
                </div>
            </div>
        );
    }
});


var SearchField = React.createClass({

        loadRegionsFromServer: function () {

            function option(value, label) {
                this.value = value;
                this.label = label;
            }

            $.ajax({
                url: "/api/regions/",
                dataType: 'json',
                cache: false,
                success: function (data) {
                    var optionsReg = [];
                    for (var i = 0; i < data.length; i++) {
                        var opt = new option(data[i].district_id + data[i].distName, data[i].distName + ":");
                        opt.disabled = true;
                        opt.color = '#E32864';
                        optionsReg.push(opt);
                        var regs = data[i].regions;
                        for (var j = 0; j < regs.length; j++) {
                            var opt = new option(regs[j].region_id, "-" + regs[j].regName);

                            optionsReg.push(opt);
                        }
                        ;
                    }
                    ;
                    this.setState({optionsReg: optionsReg});
                }.bind(this),
                error: function (xhr, status, err) {
                    console.error(this.props.url, status, err.toString());
                }.bind(this)
            });
        },

        loadSpecialitiesFromServer: function () {

            function option(value, label) {
                this.value = value;
                this.label = label;
            }

            $.ajax({
                url: "/api/specialities/",
                dataType: 'json',
                cache: false,
                success: function (data) {
                    var optionsSpec = [];
                    for (var i = 0; i < data.length; i++) {
                        optionsSpec.push(new option(data[i].speciality_id, data[i].specName))
                    }
                    ;
                    this.setState({optionsSpec: optionsSpec});
                }.bind(this),
                error: function (xhr, status, err) {
                    console.error(this.props.url, status, err.toString());
                }.bind(this)
            });
        },

        propTypes: {
            label: React.PropTypes.string,
            searchable: React.PropTypes.bool,
        },

        getInitialState()
        {
            return {
                searchable: true,
                selectSpecValue: this.props.newSpecValue,
                selectLocValue: this.props.newLocValue,
                optionsSpec: [],
                optionsReg: [],
                searchType: this.props.searchType
            };
        },

        componentDidMount() {
            this.setState({
                optionsSpec: this.loadSpecialitiesFromServer(),
                optionsReg: this.loadRegionsFromServer()
            });
        },

        renderOption: function (option) {
            return <span style={{ color: option.color }}>{option.label} {option.link}</span>;
        },

        renderLocValue: function (option) {
            return <strong style={{ color: '#add2af' }}>{option.label}</strong>;
        },

        renderLocValue: function (option) {
            return <strong style={{ color: '#add2af' }}>{option.label}</strong>;
        },

        updateSpecValue (newValue) {
            this.setState({
                selectSpecValue: newValue
            });
        },

        updateLocValue (newValue) {
            this.setState({
                selectLocValue: newValue
            });
        },

        updateType (newType) {
            this.setState({
                searchType: newType
            });
        },


        render: function () {
            return (
                <div id="search">
                    <div id="especialidade-container">
                        <label className="search-label" htmlFor="especialidade">Especialidade: </label>

                        <div name="especialidade" id="especialidade">
                            <Select ref="stateSelect" autofocus
                                    options={this.state.optionsSpec}
                                    optionRenderer={this.renderOption}
                                    value={this.state.selectSpecValue}
                                    onChange={this.updateSpecValue}
                                    valueRenderer={this.renderValue}
                                    searchable={this.state.searchable}
                                    placeholder="enter speciality"/>
                        </div>

                    </div>


                    <div id="location-container">
                        <label className="search-label" htmlFor="location">Localização: </label>

                        <div name="location" id="location">
                            <Select ref="stateSelect" autofocus
                                    options={this.state.optionsReg}
                                    optionRenderer={this.renderOption}
                                    value={this.state.selectLocValue}
                                    onChange={this.updateLocValue}
                                    valueRenderer={this.renderLocValue}
                                    searchable={this.state.searchable}
                                    placeholder="enter region"/>
                        </div>
                    </div>

                    <button className="searchlink" id="pesquisar"><Link to={"/"+this.state.searchType+"/speciality/"+this.state.selectSpecValue+"/region/"+ this.state.selectLocValue+"?children=false&home=false&page=1&orderBy=rating"} >Pesquisar</Link></button>

                </div>
            );
        }
    })
    ;

var Index = React.createClass({
    render: function () {
        return (
            <div>
                <Counters />

                <div id="top-menu">
                    <SearchField searchType="doctors" />
                </div>
                <img id="index-logo" src="/resources/images/logo.png"/>
            </div>
        );
    }
});

var DoctorsResults


ReactDOM.render(
    <Router history={createBrowserHistory()}>
        <Route path="/" component={Index}>

        </Route>
    </Router>,
    document.getElementById("container")
)