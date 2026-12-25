package repository;

import controller.db.HibernateUtil;
import dto.DeviceIntakeDto;
import entity.DeviceIntakeEntity;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class DeviceIntakeRepository {
    Session session = HibernateUtil.getSession();
    public DeviceIntakeEntity addDeviceToDb(DeviceIntakeDto deviceIntakeDto) {
        Transaction transaction = session.beginTransaction();

        DeviceIntakeEntity deviceIntakeEntity = new DeviceIntakeEntity();
        deviceIntakeEntity.setRepairId(deviceIntakeDto.getRepairId());
        deviceIntakeEntity.setCmbCustomerName(deviceIntakeDto.getCmbCustomerName());
        deviceIntakeEntity.setCmbDeviceType(deviceIntakeDto.getCmbDeviceType());
        deviceIntakeEntity.setCmbBrand(deviceIntakeEntity.getCmbBrand());
        deviceIntakeEntity.setSerielNumber(deviceIntakeDto.getSerielNumber());
        deviceIntakeEntity.setReportedFault(deviceIntakeDto.getReportedFault());
        deviceIntakeEntity.setRecievedDate(deviceIntakeDto.getRecievedDate());
        deviceIntakeEntity.setCompletionDate(deviceIntakeDto.getCompletionDate());
        deviceIntakeEntity.setAssignedTechnician(deviceIntakeEntity.getAssignedTechnician());
        deviceIntakeEntity.setServiceCharge(deviceIntakeDto.getServiceCharge());

        session.persist(deviceIntakeEntity);
        transaction.commit();
        return deviceIntakeEntity;
    }

    public String generateRepairId() {
        String prefix = "Rep";

        String HQL = "SELECT repairId FROM DeviceIntakeEntity ORDER BY repairId DESC";
        try {
            String lastRepairId = session.createQuery(HQL,String.class)
                    .setMaxResults(1)
                    .uniqueResult();

            if(lastRepairId != null){
                String lastNumber = lastRepairId.substring(prefix.length());
                int nextNumber = Integer.parseInt(lastNumber) + 1;

                return prefix + String.format("%04d", nextNumber);
            }

            return prefix + "0001";

        } catch (RuntimeException e) {
            throw new RuntimeException("Error generating Repair ID", e);
        }

    }

    public ObservableList<String> loadCustomerDb() {
        ObservableList<String> customerList = FXCollections.observableArrayList();

        String HQL = "SELECT fullName FROM CustomerEntity ORDER BY id ASC";

        try{
            customerList.addAll(
                    session.createQuery(HQL,String.class).getResultList()
            );

        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }
        return customerList;
    }
}
