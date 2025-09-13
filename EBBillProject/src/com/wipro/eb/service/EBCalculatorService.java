package com.wipro.eb.service;

import com.wipro.eb.bean.EBConsumerBean;
import com.wipro.eb.dao.EBDao;
import com.wipro.eb.util.InvalidUnitException;

public class EBCalculatorService {

    public double calculateBill(EBConsumerBean bean) throws InvalidUnitException {
        int units = bean.getUnitsConsumed();
        if (units < 0) {
            throw new InvalidUnitException("Units cannot be negative");
        }

        double amount = 0.0;

        if (units <= 100) {
            amount = 0;  // 0–100 free
        } else if (units <= 300) {
            amount = (units - 100) * 2.5;
        } else if (units <= 500) {
            amount = (200 * 2.5) + (units - 300) * 4.0;
        } else { 
            amount = (200 * 2.5) + (200 * 4.0) + (units - 500) * 6.0;
        }

        bean.setTotalAmount(amount);

        // ✅ Save in DB
        EBDao dao = new EBDao();
        dao.saveBill(bean);

        return amount;
    }
}
