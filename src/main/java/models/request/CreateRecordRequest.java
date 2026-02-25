package models.request;

import java.util.List;

public class CreateRecordRequest {

    private List<CollectionRecord> records;

    public CreateRecordRequest(List<CollectionRecord> records) {
        this.records = records;
    }

    public List<CollectionRecord> getRecords() {
        return records;
    }
}
