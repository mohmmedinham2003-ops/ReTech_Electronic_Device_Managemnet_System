package service;

import dto.DeviceIntakeDto;
import javafx.collections.ObservableList;

public interface DeviceIntakeService {
    boolean AddDeviceRepair(DeviceIntakeDto deviceIntakeDto);

    String generateRepairId();

    ObservableList<String> loadCustomer();
}
