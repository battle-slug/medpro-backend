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

var initialState = {
    location: {
        hash: "",
        search: "",
        pathname: "/",
        port: "8080",
        hostname: "localhost",
        host: "localhost:8080",
        protocol: "http:",
        origin: "http://localhost:8080",
        href: "http://localhost:8080/",
        ancestorOrigins: {}
    },
    doctors: {
        totalFound: 0,
        currentPage: 0,
        maxPage: 0,
        specialityDescription: 0,
        resultList: []
    },
    clinics: {
        totalFound: 0,
        currentPage: 0,
        maxPage: 0,
        specialityDescription: 0,
        resultList: []
    },
    home: 'all',
    kids: 'all',
    searchType: "doctors",
    orderBy: "rating",
    network: 'all',
    region: {
        region_id: "all",
        regName: ""
    },
    speciality: {
        speciality_id: "all",
        specName: "",
        locale: "pt_PT"
    },
    optionsReg: [],
    optionsSpec: [],
    doctor: {
        clinics: [],
        specialities: [],
        reviews: []
    }
};


var setRegCreator = function (optionsReg) {
    return {
        type: 'ADD_REGS',
        data: optionsReg
    }
};

var setDocCreator = function (doctor) {
    return {
        type: 'DOCTOR',
        data: doctor
    }
};

var setClinCreator = function (clinic) {
    return {
        type: 'CLINIC',
        data: clinic
    }
};

var setSpecCreator = function (optionsSpec) {
    return {
        type: 'ADD_SPECS',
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

var currentSpecIdCreator = function (specialityId) {
    return {
        type: 'SPEC_ID',
        data: specialityId
    }
};

var currentSpecNameCreator = function (specialityName) {
    return {
        type: 'SPEC_NAME',
        data: specialityName
    }
};

var currentRegIdCreator = function (regionId) {
    return {
        type: 'REG_ID',
        data: regionId
    }
};

var networkCreator = function (network) {
    return {
        type: 'NETWORK',
        data: network
    }
};

var specNameCreator = function (specName) {
    return {
        type: 'SPEC_NAME',
        data: specName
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

var docIndDispatcher = function (doctor) {
    store.dispatch(setDocCreator(doctor));
};

var setOptReducer = function (state = initialState, action) {
    console.log('itemsReducer was called with state', state, 'and action', action)

    switch (action.type) {
        case 'ADD_REGS':
            return {
                ...state,
                optionsReg: action.data
            }
        case 'ADD_SPECS':
            return {
                ...state,
                optionsSpec: action.data
            }
        case 'SEARCH_TYPE':
            return {
                ...state,
                searchType: action.data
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
        case 'SPEC_ID':
            return {
                ...state,
                specialityId: action.data
            }
        case 'SPEC_NAME':
            return {
                ...state,
                specName: action.data
            }
        case 'REG_ID':
            return {
                ...state,
                regionId: action.data
            }
        case 'NETWORK':
            return {
                ...state,
                network: action.data
            }
        case 'DOCTOR':
            return {
                ...state,
                doctor: action.data
            }
        case 'CLINIC':
            return {
                ...state,
                clinic: action.data
            }
        default:
            return state;
    }
}

const store = createStore(setOptReducer, window.__INITIAL_STATE__);

function init() {
    loadRegionsFromServer(regDispatcher);
    loadSpecialitiesFromServer(specDispatcher);
};

function mapStateToProps(state) {
    return {
        optionsReg: state.optionsReg,
        optionsSpec: state.optionsSpec,
        doctors: state.doctors,
        clinics: state.clinics,
        kids: state.kids,
        home: state.home,
        searchType: state.searchType,
        location: state.location,
        orderBy: state.orderBy,
        regionId: state.regionId,
        specialityId: state.specialityId,
        specialityName: state.specialityName,
        network: state.network,
        specName: state.specName,
        doctor: state.doctor,
        clinic: state.clinic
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

window.__INITIAL_STATE__ = initialState;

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
                selectSpecValue: this.props.specialityId == 'all' ? undefined : this.props.specialityId,
                selectRegValue: this.props.regionId == 'all' ? undefined : this.props.regionId
            };
        },


        renderOption: function (option) {
            return <span style={{ color: option.color }}>{option.label} </span>;
        },


        renderRegValue: function (option) {
            return <strong style={{ color: '#add2af' }}>{option.label}</strong>;
        },


        renderSpecValue: function (option) {
            return <strong style={{ color: '#add2af' }}>{option.label}</strong>;
        },


        updateSpecValue (newValue) {

            var tempValue = newValue == "" ? 'all' : newValue

            var specName = this.getSpecName(tempValue)
            this.props.dispatch(currentSpecIdCreator(tempValue))
            this.props.dispatch(specNameCreator(specName))
            if (this.props.searchType == 'clinics') {
                var url = formUrl('/search/clinics', [
                    {
                        name: 'speciality',
                        value: tempValue
                    },
                    {
                        name: 'region',
                        value: this.props.regionId
                    },
                    {
                        name: 'network',
                        value: this.props.network
                    },
                    {
                        name: 'page',
                        value: 1
                    },
                    {
                        name: 'orderBy',
                        value: this.props.orderBy
                    },
                ])
                this.props.history.pushState(null, url)
            } else if (this.props.searchType == 'doctors') {
                var url = formUrl('/search/doctors', [
                    {
                        name: 'speciality',
                        value: tempValue
                    },
                    {
                        name: 'region',
                        value: this.props.regionId
                    },
                    {
                        name: 'kids',
                        value: this.props.kids
                    },
                    {
                        name: 'home',
                        value: this.props.home
                    },
                    {
                        name: 'page',
                        value: 1
                    },
                    {
                        name: 'orderBy',
                        value: this.props.orderBy
                    },
                ])
                this.props.history.pushState(null, url)
            }

            this.setState({
                selectSpecValue: newValue
            });
        },

        updateRegValue (newValue) {
            var tempValue = newValue == "" ? 'all' : newValue
            this.props.dispatch(currentRegIdCreator(tempValue))
            if (this.props.searchType == 'clinics') {
                var url = formUrl('/search/clinics', [
                    {
                        name: 'speciality',
                        value: this.props.specialityId
                    },
                    {
                        name: 'region',
                        value: tempValue
                    },
                    {
                        name: 'network',
                        value: this.props.network
                    },
                    {
                        name: 'page',
                        value: 1
                    },
                    {
                        name: 'orderBy',
                        value: this.props.orderBy
                    },
                ])
                this.props.history.pushState(null, url)
            } else if (this.props.searchType == 'doctors') {
                var url = formUrl('/search/doctors', [
                    {
                        name: 'speciality',
                        value: this.props.specialityId
                    },
                    {
                        name: 'region',
                        value: tempValue
                    },
                    {
                        name: 'kids',
                        value: this.props.kids
                    },
                    {
                        name: 'home',
                        value: this.props.home
                    },
                    {
                        name: 'page',
                        value: 1
                    },
                    {
                        name: 'orderBy',
                        value: this.props.orderBy
                    },
                ])
                this.props.history.pushState(null, url)
            }
            this.setState({
                selectRegValue: newValue
            });
        },

        getSpecName: function (specId) {
            console.log("getSpecName called with id", specId)
            for (var i = 0; i < this.props.optionsSpec.length; i++) {
                if (this.props.optionsSpec[i].value == specId) {
                    console.log("New spec name is ", this.props.optionsSpec[i].label)
                    return this.props.optionsSpec[i].label
                }
            }
        },


        render: function () {
            var query = this.props.searchType == 'doctors' ? formQuery([
                {
                    name: 'speciality',
                    value: this.props.specialityId
                },
                {
                    name: 'region',
                    value: this.props.regionId
                },
                {
                    name: 'kids',
                    value: this.props.kids
                },
                {
                    name: 'home',
                    value: this.props.home
                },
                {
                    name: 'page',
                    value: 1
                },
                {
                    name: 'orderBy',
                    value: this.props.orderBy
                },
            ]) : formQuery([
                {
                    name: 'speciality',
                    value: this.props.specialityId
                },
                {
                    name: 'region',
                    value: this.props.regionId
                },
                {
                    name: 'network',
                    value: this.props.network
                },
                {
                    name: 'page',
                    value: 1
                },
                {
                    name: 'orderBy',
                    value: this.props.orderBy
                },
            ]);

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
                                    value={this.props.specialityId == 'all' ? undefined : this.props.specialityId}
                                    onChange={this.updateSpecValue}
                                    valueRenderer={this.renderSpecValue}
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
                                    value={this.state.selectRegValue}
                                    onChange={this.updateRegValue}
                                    valueRenderer={this.renderRegValue}
                                    searchable={this.state.searchable}
                                    placeholder="enter region"/>
                        </div>
                    </div>
                    {console.log("Props in Search are: ", this.props)}
                    <Link id="pesquisar"
                          to={`/search/${this.props.searchType}`}
                          query={query}>Pesquisar</Link>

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
                    <SearchField index={index}
                        {...this.props}
                                 history={this.context.history}/>
                </div>
                {console.log("IndexContainer props are ", this.props)}
                <img id="index-logo" src="/resources/images/logo.png"/>
            </div>
        );
    }
});

IndexContainer.contextTypes = {
    history: React.PropTypes.object.isRequired
};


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
                    <Link to={`/doctors/${this.props.data.doctor_id}`}><img className="circular"
                                                                            src={'/resources/pics/' + this.props.data.image + '.png'}/></Link><br />esperiençia
                    <br /> {new Date().getFullYear() - this.props.data.startedWorking} anos
                </div>

                <div className="info">
                    <Link to={`/doctors/${this.props.data.doctor_id}`}>
                        <h1>{this.props.data.firstName} {this.props.data.lastName} </h1></Link>
                    <SpecialityList data={this.props.data.specialities}/>


                    <div className="description">{this.props.data.description}</div>

                    <span className="marcar">*Marcar consulta</span>


                    <div className="price">
                        <span className="title">{this.props.data.price == null ? null : 'Preço: '}</span> <span
                        className="coast">{this.props.data.price == null ? null : this.props.data.price.toFixed(2) + ' €'}</span >
                    </div>

                    <div className="break"></div>

                    <DoctorClinicsList data={this.props.data.clinics}/>


                    <div className="rating">
                        <span className="title"> Rating </span> <span
                        className="bal"> {this.props.data.rating}</span><span className="total-bal">/10</span></div>
                    <div className="avaliacoes">
                        <span className="title">Avaliações</span> <span
                        className="bal">{this.props.data.reviewsNumber}</span>
                    </div>
                </div>
                <div className="break"></div>
            </div>
        );
    }
});

var ClinicsList = React.createClass({
    render: function () {
        var clinicNodes = this.props.data.map(function (clinic) {
            return (
                <Clinic key={clinic.clinic_id} data={clinic}>
                </Clinic>
            );
        });

        return (
            <div> {clinicNodes} </div>
        );
    }
});

var Clinic = React.createClass({
    render: function () {
        return (
            <div className="person">
                <div className="photo">
                    <img className="regular" src={'/resources/pics/' + this.props.data.image + '.png'}/>
                </div>

                <div className="info">
                    <h1> {this.props.data.commercial_name}</h1>
                    <br/>
                    <br/>


                    <div className="description">{this.props.data.description}</div>

                    <span className="marcar">*Marcar consulta</span>

                    <div className="break"></div>

                    <div>
                        <label className="collapse" htmlFor={this.props.data.clinic_id}><span
                            className="endereco">{this.props.data.address}</span><span
                            className="minutes">(show map)</span></label>
                        <input id={this.props.data.clinic_id} type="checkbox"/>

                        <div>
                            <iframe
                                width="520"
                                height="250"
                                frameBorder="0" style={{border:0}}
                                src={"https://www.google.com/maps/embed/v1/place?key=AIzaSyDZfQSO6WYiBPXi2ouQ6cmzu7JY8P95hQM&q="+encodeURIComponent(this.props.data.address)}
                                allowFullScreen>
                            </iframe>
                        </div>
                    </div>

                    <div className="rating">
                        <span className="title"> Rating </span> <span
                        className="bal"> {this.props.data.rating}</span><span className="total-bal">/10</span></div>
                    <div className="avaliacoes">
                        <span className="title">Avaliações</span> <span
                        className="bal">{this.props.data.reviewsNumber}</span>
                    </div>
                </div>
                <div className="break"></div>
            </div>
        );
    }
});

var DoctorClinicsList = React.createClass({
    render: function () {
        var clinicNodes = this.props.data.map(function (clinic) {
            return (
                <DoctorClinic key={clinic.clinic_id} data={clinic}/>
            );
        });
        return <div> {clinicNodes} </div>;
    }
});

var DoctorClinic = React.createClass({
    render: function () {
        return (
            <div>
                <label className="collapse" htmlFor={this.props.data.clinic_id}><span
                    className="clinica">{this.props.data.commercial_name}</span><span
                    className="endereco">{this.props.data.address}</span><span
                    className="minutes">(show map)</span></label>
                <input id={this.props.data.clinic_id} type="checkbox"/>

                <div>
                    <iframe
                        width="520"
                        height="250"
                        frameBorder="0" style={{border:0}}
                        src={"https://www.google.com/maps/embed/v1/place?key=AIzaSyDZfQSO6WYiBPXi2ouQ6cmzu7JY8P95hQM&q="+encodeURIComponent(this.props.data.address)}
                        allowFullScreen>
                    </iframe>
                </div>
            </div>
        );
    }
});


var SummaryMedicos = React.createClass({


    handleRating: function () {
        this.props.dispatch(orderByCreator('rating'))
    },

    handleReviews: function () {
        this.props.dispatch(orderByCreator('reviewsNumber'))
    },

    handlePrice: function () {
        this.props.dispatch(orderByCreator('price'))
    },

    render: function () {
        var queryRating = formQuery([
            {
                name: 'speciality',
                value: this.props.specialityId
            },
            {
                name: 'region',
                value: this.props.regionId
            },
            {
                name: 'kids',
                value: this.props.kids
            },
            {
                name: 'home',
                value: this.props.home
            },
            {
                name: 'page',
                value: 1
            },
            {
                name: 'orderBy',
                value: 'rating'
            },
        ])
        var queryReviews = formQuery([
            {
                name: 'speciality',
                value: this.props.specialityId
            },
            {
                name: 'region',
                value: this.props.regionId
            },
            {
                name: 'kids',
                value: this.props.kids
            },
            {
                name: 'home',
                value: this.props.home
            },
            {
                name: 'page',
                value: 1
            },
            {
                name: 'orderBy',
                value: 'reviewsNumber'
            },
        ])
        var queryPrice = formQuery([
            {
                name: 'speciality',
                value: this.props.specialityId
            },
            {
                name: 'region',
                value: this.props.regionId
            },
            {
                name: 'kids',
                value: this.props.kids
            },
            {
                name: 'home',
                value: this.props.home
            },
            {
                name: 'page',
                value: 1
            },
            {
                name: 'orderBy',
                value: 'price'
            },
        ])
        return (
            <div className="summary">
                <span className="total-medicos">{this.props.doctors.totalFound}</span> <span
                className="title-medicos">médicos</span>

                <span className="ordenar"><b>Ordenar par:</b> &nbsp;&nbsp;&nbsp;
                    <Link
                        to={`/search/${this.props.searchType}`}
                        query={queryReviews}
                        onClick={this.handleReviews}>Avaliações</Link> &nbsp;&nbsp;&nbsp;
                    <Link
                        to={`/search/${this.props.searchType}`}
                        query={queryRating}
                        onClick={this.handleRating}>Rating</Link> &nbsp;&nbsp;&nbsp;
                    <Link
                        to={`/search/${this.props.searchType}`}
                        query={queryPrice}
                        onClick={this.handlePrice}>Preço</Link>
                </span>
                <ChecksDoctors {...this.props}/>
            </div>
        );
    }
});


var SummaryClinics = React.createClass({


    handleRating: function () {
        this.props.dispatch(orderByCreator('rating'))
    },

    handleReviews: function () {
        this.props.dispatch(orderByCreator('reviewsNumber'))
    },


    render: function () {

        var queryRating = formQuery([
            {
                name: 'speciality',
                value: this.props.specialityId
            },
            {
                name: 'region',
                value: this.props.regionId
            },
            {
                name: 'network',
                value: this.props.network
            },
            {
                name: 'page',
                value: 1
            },
            {
                name: 'orderBy',
                value: 'rating'
            },
        ])
        var queryReviews = formQuery([
            {
                name: 'speciality',
                value: this.props.specialityId
            },
            {
                name: 'region',
                value: this.props.regionId
            },
            {
                name: 'network',
                value: this.props.network
            },
            {
                name: 'page',
                value: 1
            },
            {
                name: 'orderBy',
                value: 'reviewsNumber'
            },
        ])
        return (
            <div className="summary">
                <span className="total-medicos">{this.props.clinics.totalFound}</span> <span
                className="title-medicos">clinicas</span>

                <span className="ordenar"><b>Ordenar par:</b> &nbsp;&nbsp;&nbsp;
                    <Link
                        to={`/search/clinics`}
                        query={queryReviews}
                        onClick={this.handleReviews}>Avaliações</Link> &nbsp;&nbsp;&nbsp;
                    <Link
                        to={`/search/clinics`}
                        query={queryRating}
                        onClick={this.handleRating}>Rating</Link> &nbsp;&nbsp;&nbsp;
                </span>
                <RadioClinics {...this.props}/>
            </div>
        );
    }
});

var RadioClinics = React.createClass({

    handleChange: function (e) {
        console.log("RadioClinics handle change: ", e.target.value)
        console.log("This props.network is", this.props.network)
        this.props.dispatch(networkCreator(e.target.value))
        var url = formUrl('/search/clinics', [
            {
                name: 'speciality',
                value: this.props.specialityId
            },
            {
                name: 'region',
                value: this.props.regionId
            },
            {
                name: 'network',
                value: e.target.value
            },
            {
                name: 'page',
                value: 1
            },
            {
                name: 'orderBy',
                value: this.props.orderBy
            }
        ])
        this.context.history.pushState(null, url)
    },

    render: function () {
        return (
            <span className="atendimento">

                <label htmlFor="networkall">showall</label>
                <input type="radio" name="myRadioInput" value="all" id="networkall" onChange={this.handleChange}
                       checked={this.props.network=='all'}/>
                <label htmlFor="networkfalse">private</label>
                <input type="radio" name="myRadioInput" value="false" id="networkfalse" onChange={this.handleChange}
                       checked={this.props.network=='false'}/>
                <label htmlFor="networktrue">network</label>
                <input type="radio" name="myRadioInput" value="true" id="networktrue" onChange={this.handleChange}
                       checked={this.props.network=='true'}/>

            </span>
        );
    }
});

RadioClinics.contextTypes = {
    history: React.PropTypes.object.isRequired
};

var ChecksDoctors = React.createClass({
    handleChange: function (field, e) {
        console.log("handleAndTransit fired, field: ", field, "e: ", e);
        var checkedValue = e.target.checked ? e.target.checked : 'all';

        if (field == 'home') {
            var url = formUrl('/search/doctors', [
                {
                    name: 'speciality',
                    value: this.props.specialityId
                },
                {
                    name: 'region',
                    value: this.props.regionId
                },
                {
                    name: 'kids',
                    value: this.props.kids
                },
                {
                    name: 'home',
                    value: checkedValue
                },
                {
                    name: 'page',
                    value: 1
                },
                {
                    name: 'orderBy',
                    value: this.props.orderBy
                },
            ])
            this.props.dispatch(homeCreator(checkedValue))
            this.context.history.pushState(null, url)
        }
        else if (field == 'kids') {
            var url = formUrl('/search/doctors', [
                {
                    name: 'speciality',
                    value: this.props.specialityId
                },
                {
                    name: 'region',
                    value: this.props.regionId
                },
                {
                    name: 'kids',
                    value: checkedValue
                },
                {
                    name: 'home',
                    value: this.props.home
                },
                {
                    name: 'page',
                    value: 1
                },
                {
                    name: 'orderBy',
                    value: this.props.orderBy
                },
            ])
            this.props.dispatch(kidsCreator(checkedValue))
            this.context.history.pushState(null, url)
        }

    },

    render: function () {
        return (
            <span className="atendimento">
                <label htmlFor="home">Atendimento ao domicílio</label>
                        <input id="home" type="checkbox" defaultChecked={this.props.home=='all'?false:true}
                               onChange={this.handleChange.bind(this, 'home')}/>
                 <label htmlFor="kids">Para crianças</label>
                        <input id="kids" type="checkbox" defaultChecked={this.props.kids=='all'?false:true}
                               onChange={this.handleChange.bind(this, 'kids')}/>
                    </span>
        );
    }
});

ChecksDoctors.contextTypes = {
    history: React.PropTypes.object.isRequired
};


var Breadcrumbs = React.createClass({

    handleClick: function () {
        this.props.dispatch(currentRegIdCreator('all'))
        this.props.dispatch(currentSpecIdCreator('all'))
    },

    render: function () {
        var query = this.props.searchType == 'doctors' ? formQuery([
            {
                name: 'kids',
                value: this.props.kids
            },
            {
                name: 'home',
                value: this.props.home
            },
            {
                name: 'page',
                value: 1
            },
            {
                name: 'orderBy',
                value: this.props.orderBy
            },
        ]) : formQuery([
            {
                name: 'network',
                value: this.props.network
            },
            {
                name: 'page',
                value: 1
            },
            {
                name: 'orderBy',
                value: this.props.orderBy
            },
        ]);
        return ( <div>
                <div className="breadcrumbs">
                    <Link to="/"> Home </Link> / <Link to={`/search/${this.props.searchType}`}
                                                       query={query}
                                                       onClick={this.handleClick}>{this.props.searchType == 'doctors' ? 'Medicos' : 'Clinicas'}</Link>
                    /
                    <a className="current"> {this.props.specialityId == 'all' ? null : this.props.specName} </a>
                </div>

                <h1>{this.props.specialityId == 'all' ? null : this.props.specName}</h1>
                <span>{this.props.specialityDescription}</span>

                <hr/>
            </div>
        );
    }
});


function Pagination(searchType, specialityId, regionId, currentPage, maxPage, pathname, kids, home, network, orderBy) {
    var pages = [];
    console.log('Pagination ', searchType, specialityId, regionId, currentPage, maxPage, pathname, kids, home, network, orderBy)
    function page(pageText, pageClassName, pageValue, url) {
        this.pageText = pageText;
        this.pageClassName = pageClassName;
        this.pageValue = pageValue;
        this.url = url;
    }

    if (maxPage > 1) {

        if (currentPage > 1) {
            pages.push(new page("first", "first", 1, {
                to: pathname,

                query: (searchType == 'doctors') ? formQuery([
                    {
                        name: 'speciality',
                        value: specialityId
                    },
                    {
                        name: 'region',
                        value: regionId
                    },
                    {
                        name: 'kids',
                        value: kids
                    },
                    {
                        name: 'home',
                        value: home
                    },
                    {
                        name: 'page',
                        value: 1
                    },
                    {
                        name: 'orderBy',
                        value: orderBy
                    },
                ]) : formQuery([
                    {
                        name: 'speciality',
                        value: specialityId
                    },
                    {
                        name: 'region',
                        value: regionId
                    },
                    {
                        name: 'network',
                        value: network
                    },
                    {
                        name: 'page',
                        value: 1
                    },
                    {
                        name: 'orderBy',
                        value: orderBy
                    },
                ])
            }));
            pages.push(new page("previous", "previous", currentPage - 1, {
                to: pathname,

                query: (searchType == 'doctors') ? formQuery([
                    {
                        name: 'speciality',
                        value: specialityId
                    },
                    {
                        name: 'region',
                        value: regionId
                    },
                    {
                        name: 'kids',
                        value: kids
                    },
                    {
                        name: 'home',
                        value: home
                    },
                    {
                        name: 'page',
                        value: currentPage - 1,
                    },
                    {
                        name: 'orderBy',
                        value: orderBy
                    },
                ]) : formQuery([
                    {
                        name: 'speciality',
                        value: specialityId
                    },
                    {
                        name: 'region',
                        value: regionId
                    },
                    {
                        name: 'network',
                        value: network
                    },
                    {
                        name: 'page',
                        value: currentPage - 1,
                    },
                    {
                        name: 'orderBy',
                        value: orderBy
                    },
                ])
            }));
        }

        for (var i = currentPage - 3; i < currentPage + 4; i++) {
            if (i > 0 && i <= maxPage && i != currentPage) {
                pages.push(new page(i, "page", i, {
                    to: pathname,
                    query: (searchType == 'doctors') ? formQuery([
                        {
                            name: 'speciality',
                            value: specialityId
                        },
                        {
                            name: 'region',
                            value: regionId
                        },
                        {
                            name: 'kids',
                            value: kids
                        },
                        {
                            name: 'home',
                            value: home
                        },
                        {
                            name: 'page',
                            value: i,
                        },
                        {
                            name: 'orderBy',
                            value: orderBy
                        },
                    ]) : formQuery([
                        {
                            name: 'speciality',
                            value: specialityId
                        },
                        {
                            name: 'region',
                            value: regionId
                        },
                        {
                            name: 'network',
                            value: network
                        },
                        {
                            name: 'page',
                            value: i,
                        },
                        {
                            name: 'orderBy',
                            value: orderBy
                        },
                    ])
                }));
            }
            if (i == currentPage) {
                pages.push(new page(i, "current", i, {
                    to: pathname,
                    query: (searchType == 'doctors') ? formQuery([
                        {
                            name: 'speciality',
                            value: specialityId
                        },
                        {
                            name: 'region',
                            value: regionId
                        },
                        {
                            name: 'kids',
                            value: kids
                        },
                        {
                            name: 'home',
                            value: home
                        },
                        {
                            name: 'page',
                            value: i,
                        },
                        {
                            name: 'orderBy',
                            value: orderBy
                        },
                    ]) : formQuery([
                        {
                            name: 'speciality',
                            value: specialityId
                        },
                        {
                            name: 'region',
                            value: regionId
                        },
                        {
                            name: 'network',
                            value: network
                        },
                        {
                            name: 'page',
                            value: i,
                        },
                        {
                            name: 'orderBy',
                            value: orderBy
                        },
                    ])
                }));
            }
        }

        if (currentPage < maxPage) {
            pages.push(new page("next", "next", currentPage + 1, {
                to: pathname,
                query: (searchType == 'doctors') ? formQuery([
                    {
                        name: 'speciality',
                        value: specialityId
                    },
                    {
                        name: 'region',
                        value: regionId
                    },
                    {
                        name: 'kids',
                        value: kids
                    },
                    {
                        name: 'home',
                        value: home
                    },
                    {
                        name: 'page',
                        value: currentPage + 1,
                    },
                    {
                        name: 'orderBy',
                        value: orderBy
                    },
                ]) : formQuery([
                    {
                        name: 'speciality',
                        value: specialityId
                    },
                    {
                        name: 'region',
                        value: regionId
                    },
                    {
                        name: 'network',
                        value: network
                    },
                    {
                        name: 'page',
                        value: currentPage + 1,
                    },
                    {
                        name: 'orderBy',
                        value: orderBy
                    },
                ])
            }));
            pages.push(new page("last", "last", maxPage, {
                to: pathname,
                query: (searchType == 'doctors') ? formQuery([
                    {
                        name: 'speciality',
                        value: specialityId
                    },
                    {
                        name: 'region',
                        value: regionId
                    },
                    {
                        name: 'kids',
                        value: kids
                    },
                    {
                        name: 'home',
                        value: home
                    },
                    {
                        name: 'page',
                        value: maxPage,
                    },
                    {
                        name: 'orderBy',
                        value: orderBy
                    },
                ]) : formQuery([
                    {
                        name: 'speciality',
                        value: specialityId
                    },
                    {
                        name: 'region',
                        value: regionId
                    },
                    {
                        name: 'network',
                        value: network
                    },
                    {
                        name: 'page',
                        value: maxPage,
                    },
                    {
                        name: 'orderBy',
                        value: orderBy
                    },
                ])
            }));
        }

    }
    console.log('Pagination pages: ', pages)
    return (pages);

}


var PageList = React.createClass({
    render: function () {
        console.log("PageList ", this.props)
        var data = Pagination(this.props.searchType, this.props.specialityId, this.props.regionId, this.props.entities.currentPage, this.props.entities.maxPage, this.props.location.pathname, this.props.kids, this.props.home, this.props.network, this.props.orderBy);
        var pageNodes = data.map(function (page) {
            return (
                <Page key={page.pageValue + page.pageText} data={page}>
                </Page>
            );
        });

        return (
            <div className="pagination">
                {pageNodes}
            </div>);
    }
});

var Page = React.createClass({
    render: function () {
        return (

            <Link to={`${this.props.data.url.to}`} query={this.props.data.url.query}
                  className={this.props.data.pageClassName}>{this.props.data.pageText}</Link>
        );
    }
});

var SpecList = React.createClass({
    render: function () {
        var specNodes = [];

        for (var i = 0; i < this.props.optionsSpec.length; i++) {
            specNodes.push(<Spec key={this.props.optionsSpec[i].value}
                                 data={this.props.optionsSpec[i]}
                                 searchType={this.props.searchType}
                                 dispatch={this.props.dispatch}
                                 orderBy={this.props.orderBy}
                                 network={this.props.network}
                                 kids={this.props.kids}
                                 home={this.props.home}/>)
        }
        ;

        return ( <div className="specs">
            <h1>Todas as especialidades</h1>
            <ul>
                {specNodes}
            </ul>

        </div>);
    }
});

var Spec = React.createClass({
    handleClick: function () {
        this.props.dispatch(currentSpecIdCreator(this.props.data.value))
        this.props.dispatch(specNameCreator(this.props.data.label))
    },

    render: function () {
        var query = this.props.searchType == 'doctors' ? formQuery([
            {
                name: 'speciality',
                value: this.props.data.value
            },
            {
                name: 'kids',
                value: this.props.kids
            },
            {
                name: 'home',
                value: this.props.home
            },
            {
                name: 'page',
                value: 1
            },
            {
                name: 'orderBy',
                value: this.props.orderBy
            },
        ]) : formQuery([
            {
                name: 'speciality',
                value: this.props.data.value
            },
            {
                name: 'network',
                value: this.props.network
            },
            {
                name: 'page',
                value: 1
            },
            {
                name: 'orderBy',
                value: this.props.orderBy
            },
        ]);

        return (
            <li><Link to={`/search/${this.props.searchType}`}
                      query={query}
                      onClick={this.handleClick}>{this.props.data.label}
            </Link></li>
        );
    }
});

function fetch(location) {

    console.log("Location in fetch is ", location);
    store.dispatch(locationCreator(location));
    var url = "/api" + location.pathname + location.search;
    console.log("Url in fetch is ", url);
    if (location.pathname.indexOf("search/doctors") > -1) {
        loadResultsFromServer(url, docDispatcher)
    }
    else if (location.pathname.indexOf("search/clinics") > -1) {
        loadResultsFromServer(url, clinDispatcher)
    }
    else if (location.pathname.indexOf("/doctors") == 0) {
        loadResultsFromServer(url, docIndDispatcher)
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

    handleTab: function () {
        console.log("handleTabDoctor fired, field");
        var url = formUrl('/search/clinics', [
            {
                name: 'speciality',
                value: this.props.specialityId
            },
            {
                name: 'region',
                value: this.props.regionId
            },
            {
                name: 'network',
                value: this.props.network
            },
            {
                name: 'page',
                value: 1
            },
            {
                name: 'orderBy',
                value: this.props.orderBy == 'price' ? 'rating' : this.props.orderBy
            },
        ])
        this.props.dispatch(searchTypeCreator('clinics'))
        this.context.history.pushState(null, url)
    },


    render: function () {
        var index = false;

        return (
            <div>
                <Header />

                <div id="top-menu">
                    <div className="tabs">
                        <div className="button1notactive" onClick={this.handleTab}>* Clínicas</div>
                        <div className="button2active">* Médicos</div>
                        <span className="text">Encontre o seu médico ou clínica preferida</span>
                        <span className="arrows"></span>
                        <span className="text">Marque a sua consulta on-line!</span>
                    </div>

                    <SearchField index={index}
                        {...this.props}/>
                </div>

                <div id="body">
                    <div className="main">
                        <Breadcrumbs specialityDescription={this.props.doctors.specialityDescription}
                            {...this.props}/>
                        <SummaryMedicos {...this.props}>
                            <ChecksDoctors {...this.props} />
                        </SummaryMedicos>
                        <DoctorsList data={this.props.doctors.resultList}/>
                        <PageList entities={this.props.doctors}
                            {...this.props}/>

                        <div className="break"></div>

                        <div className="bottom-text">Deixe-nos os seus comentários. Eles permitem-nos tornar o nosso
                            serviço melhor e mais conveniente para si
                        </div>
                    </div>
                    <SpecList {...this.props}/>
                </div>
                <img id="index-logo" src="/resources/images/logo.png"/>
            </div>
        );
    }
});

DoctorsContainer.contextTypes = {
    history: React.PropTypes.object.isRequired
};

var Doctors = connect(mapStateToProps)(DoctorsContainer);

var Header = React.createClass({
    render: function () {
        return (
            <div id="header">
                <a href="/" className="search">Pesquisa livre</a>
                <Link to="/" className="logo"></Link>

                <div className="lang">
                    <a href="">EN</a> / <a href="" className="current">PT</a>
                </div>
            </div>
        );
    }
});

function formUrl(pathname, parameters) {
    console.log('FormUrl parameters are ', parameters)
    var url = pathname
    for (var i = 0; i < parameters.length; i++) {
        if (parameters[i].value == null || parameters[i].value == undefined || parameters[i].value == '' || parameters[i].value == 'all') {
            continue
        }
        else {
            url = url.indexOf('?') > 0 ? url.concat('&', parameters[i].name, '=', parameters[i].value) : url.concat('?', parameters[i].name, '=', parameters[i].value)
        }
    }
    console.log('FormUrl final url is ', url)
    return url
}

function formQuery(parameters) {
    var query = {};
    for (var i = 0; i < parameters.length; i++) {
        if (parameters[i].value == null || parameters[i].value == undefined || parameters[i].value == '' || parameters[i].value == 'all') {
            continue
        } else {
            query[parameters[i].name] = parameters[i].value
        }
    }
    return query
}

var ClinicsContainer = React.createClass({
    handleTab: function () {
        this.props.dispatch(searchTypeCreator('doctors'))
        var url = formUrl('/search/doctors', [
            {
                name: 'speciality',
                value: this.props.specialityId
            },
            {
                name: 'region',
                value: this.props.regionId
            },
            {
                name: 'kids',
                value: this.props.kids
            },
            {
                name: 'home',
                value: this.props.home
            },
            {
                name: 'page',
                value: 1
            },
            {
                name: 'orderBy',
                value: this.props.orderBy
            },
        ]);
        this.context.history.pushState(null, url)
    },

    render: function () {
        var index = false;
        return (
            <div>
                <Header />

                <div id="top-menu">

                    <div className="tabs">
                        <div className="button1active">* Clínicas</div>
                        <div className="button2notactive" onClick={this.handleTab}>* Médicos</div>
                        <span className="text">Encontre o seu médico ou clínica preferida</span>
                        <span className="arrows"></span>
                        <span className="text">Marque a sua consulta on-line!</span>
                    </div>

                    <SearchField index={index}
                        {...this.props}/>
                </div>
                <div id="body">
                    <div className="main">
                        <Breadcrumbs specialityDescription={this.props.clinics.specialityDescription}
                            {...this.props}/>
                        <SummaryClinics {...this.props}/>
                        <ClinicsList data={this.props.clinics.resultList}/>

                        <PageList entities={this.props.clinics}
                            {...this.props}/>

                        <div className="break"></div>

                        <div className="bottom-text">Deixe-nos os seus comentários. Eles permitem-nos tornar o nosso
                            serviço melhor e mais conveniente para si
                        </div>
                    </div>
                    <SpecList {...this.props}/>
                </div>
                <img
                    id="index-logo"
                    src="/resources/images/logo.png"/>
            </div>
        );
    }
});

ClinicsContainer.contextTypes = {
    history: React.PropTypes.object.isRequired
};

var Clinics = connect(mapStateToProps)(ClinicsContainer);

var history = createBrowserHistory();
history.listen(() => fetch(location));


var BcInd = React.createClass({

    handleClick: function () {
        this.props.dispatch(currentRegIdCreator('all'))
        this.props.dispatch(currentSpecIdCreator('all'))
    },


    render: function () {

        var query = this.props.searchType == 'doctors' ? formQuery([
            {
                name: 'kids',
                value: this.props.kids
            },
            {
                name: 'home',
                value: this.props.home
            },
            {
                name: 'page',
                value: 1
            },
            {
                name: 'orderBy',
                value: this.props.orderBy
            },
        ]) : formQuery([
            {
                name: 'network',
                value: this.props.network
            },
            {
                name: 'page',
                value: 1
            },
            {
                name: 'orderBy',
                value: this.props.orderBy
            },
        ]);

        return ( <div>
                <div className="breadcrumbs">
                    <Link to="/"> Home </Link> / <Link to={`/search/${this.props.searchType}`}
                                                       query={query}
                                                       onClick={this.handleClick}>{this.props.searchType == 'doctors' ? 'Medicos' : 'Clinicas'}</Link>
                    /
                    <Link to={`/search/${this.props.searchType}`}
                          query={{speciality: this.props.specialityId}}>{this.props.specialityId == 'all' ? null : this.props.specialityId == undefined ? null : this.props.specName + ' / ' }</Link>
                    <a className="current">{this.props.searchType == 'doctors' ? this.props.doctor.firstName + ' ' + this.props.doctor.lastName : this.props.clinic.commercial_name}</a>
                </div>

                <hr/>
            </div>
        );
    }
});


var ReviewList = React.createClass({
    render: function () {
        var reviewNodes = this.props.data.map(function (review) {
            return (
                <Review key={review.review_id} data={review}>
                </Review>
            );
        });
        return (
            <div> {reviewNodes}</div>
        )
    }
});

var Review = React.createClass({
    render: function () {
        return (
            <div className="aval">
                <span>{this.props.data.authorName}</span><span data-rating={this.props.data.scoreProf}>Profisionalismo</span><span data-rating={this.props.data.scoreAtent}>Atenção</span><span data-rating={this.props.data.scorePrice}>Preço\Qualidade</span><div>{this.props.data.reviewText}</div>
            </div>
        );
    }
});


var DocContainer = React.createClass({
    handleTab: function () {
        console.log("handleTabDoctor fired, field");
        var url = formUrl('/search/clinics', [
            {
                name: 'speciality',
                value: this.props.specialityId
            },
            {
                name: 'region',
                value: this.props.regionId
            },
            {
                name: 'network',
                value: this.props.network
            },
            {
                name: 'page',
                value: 1
            },
            {
                name: 'orderBy',
                value: this.props.orderBy == 'price' ? 'rating' : this.props.orderBy
            },
        ])
        this.props.dispatch(searchTypeCreator('clinics'))
        this.context.history.pushState(null, url)
    },

    render: function () {
        var index = false


        return (
            <div>
                <Header />

                <div id="top-menu">
                    <div className="tabs">
                        <div className="button1notactive" onClick={this.handleTab}>* Clínicas</div>
                        <div className="button2active">* Médicos</div>
                        <span className="text">Encontre o seu médico ou clínica preferida</span>
                        <span className="arrows"></span>
                        <span className="text">Marque a sua consulta on-line!</span>
                    </div>

                    <SearchField index={index}
                        {...this.props}/>
                </div>

                <div id="body">
                    <div className="main">
                        <BcInd {...this.props}/>
                        <Doctor data={this.props.doctor}/>

                        <div className="break"></div>

                        <table id="detail" width="100%" cellPadding="5" cellSpacing="0">
                            <tbody>
                            <tr>
                                <td className="title" width="150">Serviços</td>
                                <td className="text">{this.props.doctor.services}</td>
                            </tr>


                            <tr>
                                <td className="title">Cursos</td>
                                <td className="text">{this.props.doctor.courses}</td>
                            </tr>
                            </tbody>
                        </table>
                        <div className="break"></div>
                        <hr />
                        <h1>Avaliações</h1>
                        <ReviewList data={this.props.doctor.reviews}/>
                        <hr />
                        <div className="bottom-text">Deixe-nos os seus comentários. Eles permitem-nos tornar o nosso
                            serviço melhor e mais conveniente para si
                        </div>
                    </div>
                    <SpecList {...this.props}/>
                </div>
                <img id="index-logo" src="/resources/images/logo.png"/>
            </div>
        )
    }
});

DocContainer.contextTypes = {
    history: React.PropTypes.object.isRequired
};

var Doc = connect(mapStateToProps)(DocContainer);

ReactDOM.render(
    <Provider store={store}>
        <Router history={history}>
            <Route path="/" component={Index}>
            </Route>
            <Route path="/search/doctors" component={Doctors}/>
            <Route path="/search/clinics" component={Clinics}/>

            <Route path="/doctors/:doctor_id" component={Doc}/>
        </Router>
    </Provider>,
    document.getElementById("container")
)