package service.impl;

import dto.DeviceIntakeDto;
import entity.DeviceIntakeEntity;
import javafx.collections.ObservableList;
import repository.DeviceIntakeRepository;
import service.DeviceIntakeService;

public class DeviceIntakeServiceImpl implements DeviceIntakeService {
    DeviceIntakeRepository deviceIntakeRepository = new DeviceIntakeRepository();
    @Override
    public boolean AddDeviceRepair(DeviceIntakeDto deviceIntakeDto) {
        DeviceIntakeEntity deviceIntakeEntity = deviceIntakeRepository.addDeviceToDb(deviceIntakeDto);
        return deviceIntakeEntity != null;
    }

    @Override
    public String generateRepairId() {
       return deviceIntakeRepository.generateRepairId();

    }

    @Override
    public ObservableList<String> loadCustomer() {
        return deviceIntakeRepository.loadCustomerDb();
    }
}
