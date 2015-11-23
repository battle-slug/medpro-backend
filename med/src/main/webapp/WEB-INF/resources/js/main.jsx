var React = require('react');
var ReactDOM = require('react-dom');
var Router = require('react-router').Router;
var Route = require('react-router').Route;
var Link = require('react-router').Link;
var createBrowserHistory = require('history/lib/createBrowserHistory');
var Select = require('react-select');
var createStore = require('redux').createStore;
var Provider = require('react-redux').Provider;
var connect = require('react-redux').connect;

window.onload = init;

var optionsReg = [];

var optionsSpec = [];

var setRegCreator = function (optionsReg) {
    return {
        type: 'ADD_REG',
        data: optionsReg
    }
};

var setSpecCreator = function (optionsSpec) {
    return {
        type: 'ADD_SPEC',
        data: optionsSpec
    }
};

var homeCreator = function (home) {
    return {
        type: 'HOME',
        data: home
    }
};

var kidsCreator = function (kids) {
    return {
        type: 'KIDS',
        data: kids
    }
};

var orderByCreator = function (orderBy) {
    return {
        type: 'ORDER_BY',
        data: orderBy
    }
};

var searchTypeCreator = function (searchType) {
    return {
        type: 'SEARCH_TYPE',
        data: searchType
    }
};

var doctorsCreator = function (doctors) {
    return {
        type: 'DOCTORS',
        data: doctors
    }
};

var clinicsCreator = function (clinics) {
    return {
        type: 'CLINICS',
        data: clinics
    }
};

var locationCreator = function (location) {
    return {
        type: 'LOCATION',
        data: location
    }
};

var regDispatcher = function (optionsReg) {
    store.dispatch(setRegCreator(optionsReg));
};

var specDispatcher = function (optionsSpec) {
    store.dispatch(setSpecCreator(optionsSpec))
};

var docDispatcher = function (doctors) {
    store.dispatch(doctorsCreator(doctors));
};

var clinDispatcher = function (clinics) {
    store.dispatch(clinicsCreator(clinics));
};

var setOptReducer = function (state = {}, action) {
    console.log('itemsReducer was called with state', state, 'and action', action)

    switch (action.type) {
        case 'ADD_REG':
            return {
                ...state,
                optionsReg: action.data
            }
        case 'ADD_SPEC':
            return {
                ...state,
                optionsSpec: action.data
            }
        case 'DOCTORS':
            return {
                ...state,
                doctors: action.data
            }
        case 'CLINICS':
            return {
                ...state,
                clinics: action.data
            }
        case 'HOME':
            return {
                ...state,
                home: action.data
            }
        case 'KIDS':
            return {
                ...state,
                kids: action.data
            }
        case 'LOCATION':
            return {
                ...state,
                location: action.data
            }
        case 'ORDER_BY':
            return {
                ...state,
                orderBy: action.data
            }
        default:
            return state;
    }
}

var ResultsReducer = function (state = [], action) {
    console.log('itemsReducer was called with state', state, 'and action', action)
    switch (action.type) {
        case 'DOCTORS':
            return {
                ...state,
                doctors: action.data
            }
        case 'CLINICS':
            return {
                ...state,
                clinics: action.data
            }
        default:
            return state;
    }
}

const store = createStore(setOptReducer, {});

function init() {
    loadRegionsFromServer(regDispatcher);
    loadSpecialitiesFromServer(specDispatcher);
    docDispatcher(
        {
            totalFound: 0,
            currentPage: 0,
            maxPage: 0,
            specialityDescription: 0,
            resultList: []
        }
    );
    store.dispatch(homeCreator(false));
    store.dispatch(kidsCreator(false));
    store.dispatch(searchTypeCreator('doctors'));
    store.dispatch(orderByCreator('rating'))
};

function mapStateToProps(state) {
    return {
        optionsReg: state.optionsReg,
        optionsSpec: state.optionsSpec,
        doctors: state.doctors,
        clinics: state.clinics,
        kids: state.kids,
        home: state.home,
        location: state.location,
        orderBy: state.orderBy
    };
};


function loadRegionsFromServer(callback) {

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
            callback(optionsReg);
        }.bind(this),
        error: function (xhr, status, err) {
            console.error(this.props.url, status, err.toString());
        }.bind(this)
    });
};

function loadSpecialitiesFromServer(callback) {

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
            callback(optionsSpec);
        }.bind(this),
        error: function (xhr, status, err) {
            console.error(this.props.url, status, err.toString());
        }.bind(this)
    });
};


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
                <a href="" className="search">Pesquisa livre</a>
                <a href="" className="logo"></a>

                <div className="lang">
                    <a href="">EN</a> / <a href="" class="current">PT</a>
                </div>
            </div>
        );
    }
});


var SearchField = React.createClass({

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
            };
        },


        renderOption: function (option) {
            return <span style={{ color: option.color }}>{option.label} {option.link}</span>;
        },


        renderValue: function (option) {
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


        render: function () {
            var indexSearchStyle = {
                marginTop: 74
            };
            return (

                <div style={(this.props.index) ? indexSearchStyle : {}} id="search">
                    <div id="especialidade-container">
                        <label className="search-label" htmlFor="especialidade">Especialidade: </label>

                        <div name="especialidade" id="especialidade">
                            <Select ref="stateSelect" autofocus
                                    options={this.props.optionsSpec}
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
                            <Select ref="stateSelect"
                                    options={this.props.optionsReg}
                                    optionRenderer={this.renderOption}
                                    value={this.state.selectLocValue}
                                    onChange={this.updateLocValue}
                                    valueRenderer={this.renderValue}
                                    searchable={this.state.searchable}
                                    placeholder="enter region"/>
                        </div>
                    </div>
                    {console.log("Props in Search are: ", this.props)}
                    <Link id="pesquisar"
                          to={`/${this.props.searchType}/speciality/${this.state.selectSpecValue}/region/${this.state.selectLocValue}`}
                          query={{ kids: this.props.kids, home: this.props.home, page: 1, orderBy: "rating" }}>Pesquisar</Link>

                </div>
            );
        }
    })
    ;


var IndexContainer = React.createClass({
    render: function () {
        var index = true;
        return (
            <div>
                <Counters />

                <div id="top-menu">
                    <SearchField index={index} optionsSpec={this.props.optionsSpec} kids={this.props.kids}
                                 home={this.props.home} dispatch={this.props.dispatch}
                                 optionsReg={this.props.optionsReg}
                                 searchType="doctors"/>
                </div>
                {console.log("IndexContainer props are ", this.props)}
                <img id="index-logo" src="/resources/images/logo.png"/>
            </div>
        );
    }
});

var Index = connect(mapStateToProps)(IndexContainer);

var DoctorsList = React.createClass({
    render: function () {
        var doctorNodes = this.props.data.map(function (doctor) {
            return (
                <Doctor key={doctor.doctor_id} data={doctor}>
                </Doctor>
            );
        });

        return (
            <div> {doctorNodes} </div>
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
    render: function () {
        var specNodes = this.props.data.map(function (speciality) {
            return (
                <Speciality key={speciality.speciality_id} data={speciality.specName}>
                </Speciality>
            );
        });
        specNodes = intersperse(specNodes, ", ");

        return (
            <div className="person-speciality">{specNodes}</div>
        );
    }
});


var Speciality = React.createClass({
    render: function () {
        return (
            <span> {this.props.data}</span>
        );
    }
});


var Doctor = React.createClass({
    render: function () {
        return (
            <div className="person">
                <div className="photo">
                    <img className="circular" src={'/resources/pics/' + this.props.data.image + '.png'}/><br />esperiençia
                    <br /> {new Date().getFullYear() - this.props.data.startedWorking} anos
                </div>

                <div className="person-info">
                    <h1> {this.props.data.firstName} {this.props.data.lastName} </h1>
                    < SpecialityList data={this.props.data.specialities}/>


                    <div className="person-description">{this.props.data.description}</div>

                    <span className="marcar">*Marcar consulta</span>

                    <div className="price">
                        <span className="title">Preço: </span> <span className="coast">{this.props.data.price} €</span >
                    </div>

                    <div className="break"></div>

                    <table width="100%" cellSpacing="0" cellPadding="3">
                        <tbody></tbody>
                    </table>

                    <div className="rating">
                        <span className="title"> Rating </span> <span
                        className="bal"> {this.props.data.rating}</span><span className="total-bal">/10</span></div>
                    <div className="avaliacoes">
                        <span className="title">Avaliações</span> <span className="bal">{this.props.data.reviews}</span>
                    </div>
                </div>
                <div className="break"></div>
            </div>
        );
    }
});

var DoctorClinicsList = React.createClass({
    render: function () {
        return ( < DoctorClinic />);
    }
});

var DoctorClinic = React.createClass({
    render: function () {
        return (

            < tr >
                < td className="clinica"
                     width="200"> Clinica 1
                </td>
                < td className="endereco"
                     width="200"> Endereço
                </td>
                < td >< span className="minutes"> 14 min </span > á pé</td>
            </tr>
        );
    }
});

var SummaryMedicos = React.createClass({

    handleChange: function (field, e) {
        console.log("handle change fired, field: ", field, "e: ", e)
        if (field == 'home') {
            this.props.dispatch(homeCreator(e.target.checked))
        }
        else if (field == 'kids') {
            this.props.dispatch(kidsCreator(e.target.checked))
        }
    },

    render: function () {
        var checked = true;
        return (
            <div className="summary">
                <span className="total-medicos">{this.props.totalFound}</span> <span
                className="title-medicos">médicos</span>

                <span className="ordenar"><b>Ordenar par:</b> &nbsp;&nbsp;&nbsp;<u>Avaliações</u> &nbsp;&nbsp;&nbsp;<u>Rating</u> &nbsp;&nbsp;&nbsp;
                    <u>Preço</u></span>

                        <span className="atendimento">
                        Atendimento ao domicílio
                        <input type="checkbox" defaultChecked={this.props.home}
                               onChange={this.handleChange.bind(this, 'home')}/>
                        Para crianças
                        <input type="checkbox" defaultChecked={this.props.kids}
                               onChange={this.handleChange.bind(this, 'kids')}/>
                        </span>
            </div>
        );
    }
});

var BreadMedicos = React.createClass({

    render: function () {
        return ( < div >
                < div className="breadcrumbs">
                    < a href="/"> Home </a> \ <a href="#">Medicos</a > \ < a href="#"
                                                                             className="current"> Andrologia </a>
                </div >

                <h1> specialityName </h1> <span>{this.props.description}</span>

                <hr/>
            </div>
        );
    }
});

function Pagination(currentPage, maxPage) {
    var current = currentPage;
    var max = maxPage;
    var pages = [];
console.log("Pagination currentPage",current, "and maxPage ", max)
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
    render: function () {
        var location=this.props.location;
        var pageNodes = this.props.data.map(function (page, location) {
            return (
                <Page key={page.pageValue + page.pageText} data={page} location={location}>
                </Page>
            );
        });

        return ( < div className="pagination"> {
            pageNodes
        } </div>);
    }
});

var Page = React.createClass({
    render: function () {
        var newUrl = ""+this.props.location.pathname+this.props.location.search;
        newUrl.replace(/page=.+&/,"page="+this.props.data.value);
        console.log("New url in Page is ",newUrl);
        return (
            <Link to="/doctors/speciality/1/region/1?kids=false&home=false&page=1&orderBy=price"
                  className={this.props.data.pageClassName}>{this.props.data.pageText}</Link>
        );
    }
});


function fetchTest(location) {
    console.log("location now is ", location)
}

function fetch(location) {

    console.log("Location in fetch is ", location);
    store.dispatch(locationCreator(location));
    var url = "/api" + location.pathname + location.search;
    console.log("Url in fetch is ", url);
    if (location.pathname.indexOf("doctors") > -1) {
        loadResultsFromServer(url, docDispatcher)
    }
    else if (location.pathname.indexOf("clinics") > -1) {
        loadResultsFromServer(url, clinDispatcher)
    }

};


function loadResultsFromServer(url, callback) {
    var newurl = url;
    $.ajax({
        url: newurl,
        dataType: 'json',
        cache: false,
        success: (function (data) {
            console.log("data in loadResultsFromServer is ", data, "url is ", newurl);
            callback(data);
        }).bind(this),
        error: (function (xhr, status, err) {
            console.error("Error in loadResultsFromServer, url is ", newurl, status, err.toString());
        }).bind(this)
    });
};

var DoctorsContainer = React.createClass({


    render: function () {
        var index = false;
        var pageData = Pagination(this.props.doctors.currentPage, this.props.doctors.maxPage, );
        console.log("DoctorsContainer props ", this.props.query)
        return (
            <div>
                <div id="header">
                    <a href="/" className="search">Pesquisa livre</a>
                    <Link to="/" className="logo"></Link>

                    <div className="lang">
                        <a href="">EN</a> / <a href="" className="current">PT</a>
                    </div>
                </div>
                <div id="top-menu">

                    <div className="tabs">
                        <div className="button1">* Clínicas</div>
                        <div className="button2">* Médicos</div>
                        <span className="text">Encontre o seu médico ou clínica preferida</span>
                        <span className="arrows"></span>
                        <span className="text">Marque a sua consulta on-line!</span>
                    </div>

                    <SearchField index={index} optionsSpec={this.props.optionsSpec} optionsReg={this.props.optionsReg}
                                 kids={this.props.kids}
                                 home={this.props.home} dispatch={this.props.dispatch}
                                 searchType={this.props.searchType}/>
                </div>

                <div id="body">
                    <div className="main">
                        <BreadMedicos description={this.props.doctors.specialityDescription}/>
                        <SummaryMedicos orderBy={this.props.orderBy} totalFound={this.props.doctors.totalFound} kids={this.props.kids}
                                        home={this.props.home} dispatch={this.props.dispatch}
                                        params={this.props.params}/>
                        <DoctorsList data={this.props.doctors.resultList}/>
                        <PageList orderBy={this.props.orderBy} data={pageData} kids={this.props.kids}
                                  home={this.props.home} pathname={this.props.location.pathname}/>
                    </div>
                </div>
                <img id="index-logo" src="/resources/images/logo.png"/>
            </div>
        );
    }
});


var Doctors = connect(mapStateToProps)(DoctorsContainer);

var history = createBrowserHistory();
history.listen(() => fetch(location));


ReactDOM.render(
    <Provider store={store}>

        <Router history={history}>
            <Route path="/" component={Index}>
            </Route>
            <Route path="doctors/speciality/:speciality_id/region/:region_id" component={Doctors}/>
        </Router>
    </Provider>,
    document.getElementById("container")
)