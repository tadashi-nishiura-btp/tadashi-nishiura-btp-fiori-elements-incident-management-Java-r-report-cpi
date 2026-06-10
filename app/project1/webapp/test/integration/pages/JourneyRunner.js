sap.ui.define([
    "sap/fe/test/JourneyRunner",
	"listreportpage/project1/test/integration/pages/IncidentsList",
	"listreportpage/project1/test/integration/pages/IncidentsObjectPage"
], function (JourneyRunner, IncidentsList, IncidentsObjectPage) {
    'use strict';

    var runner = new JourneyRunner({
        launchUrl: sap.ui.require.toUrl('listreportpage/project1') + '/test/flpSandbox.html#listreportpageproject1-tile',
        pages: {
			onTheIncidentsList: IncidentsList,
			onTheIncidentsObjectPage: IncidentsObjectPage
        },
        async: true
    });

    return runner;
});

