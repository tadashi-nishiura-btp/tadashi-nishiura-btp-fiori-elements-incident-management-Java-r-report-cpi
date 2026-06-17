package customer.bookshop.handlers;


import org.springframework.stereotype.Component;
import java.util.List;
import com.sap.cds.services.handler.EventHandler;
import com.sap.cds.services.handler.annotations.Before;
import com.sap.cds.services.handler.annotations.ServiceName;

import cds.gen.incidentservice.Incidents;
import cds.gen.incidentservice.Incidents_;
import cds.gen.incidentservice.IncidentService;
import cds.gen.incidentservice.IncidentService_;

@Component
@ServiceName(IncidentService_.CDS_NAME)
public class IncidentServiceHandler implements EventHandler {

    @Before(event = IncidentService.EVENT_CREATE, entity = Incidents_.CDS_NAME)
    public void beforeCreate(List<Incidents> incidents) {
        // 処理
    }
}