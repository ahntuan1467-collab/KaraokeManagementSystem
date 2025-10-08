package karaoke.service;

import karaoke.model.Customer;
import karaoke.exception.CustomException;
import karaoke.util.LoggerUtil;

import java.io.*;
import java.util.*;

public class CustomerService {
    private List<Customer> customers = new ArrayList<>();

    public void addCustomer(Customer c) throws CustomException {
        try {
            if (c == null) {
                throw new CustomException("Không thể thêm khách hàng null");
            }
            customers.add(c);
        } catch (CustomException e) {
            LoggerUtil.logError("Lỗi khi thêm khách hàng: " + e.getMessage());
            throw e;
        }
    }

    public Customer findById(String id) throws CustomException {
        try {
            if (id == null || id.isEmpty()) {
                throw new CustomException("ID khách hàng không hợp lệ");
            }

            for (Customer c : customers) {
                if (c.getId().equalsIgnoreCase(id)) {
                    return c;
                }
            }
            throw new CustomException("Không tìm thấy khách hàng có ID: " + id);
        } catch (CustomException e) {
            LoggerUtil.logError("Lỗi khi tìm khách hàng: " + e.getMessage());
            throw e;
        }
    }

    public boolean removeCustomer(String id) throws CustomException {
        try {
            if (id == null || id.isEmpty()) {
                throw new CustomException("ID khách hàng không hợp lệ");
            }
            boolean removed = customers.removeIf(c -> c.getId().equalsIgnoreCase(id));
            if (!removed) {
                throw new CustomException("Không tìm thấy khách hàng để xóa: " + id);
            }
            return true;
        } catch (CustomException e) {
            LoggerUtil.logError("Lỗi khi xóa khách hàng: " + e.getMessage());
            throw e;
        }
    }

    public List<Customer> getAllCustomers() {
        return customers;
    }

    // --- Đọc dữ liệu từ file ---
    public void loadFromFile() throws CustomException {
        File f = new File("customers.txt");
        if (!f.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split("\\|");
                if (p.length >= 6) {
                    customers.add(new Customer(
                            p[0], p[1], p[2], p[3],
                            Double.parseDouble(p[4]),
                            p.length > 5 ? p[5] : ""
                    ));
                }
            }
        } catch (IOException e) {
            LoggerUtil.logError("Lỗi IO khi đọc file khách hàng: " + e.getMessage());
            throw new CustomException("Không thể đọc file khách hàng", e);
        } catch (Exception e) {
            LoggerUtil.logError("Lỗi không xác định khi đọc file khách hàng: " + e.getMessage());
            throw new CustomException("Lỗi không xác định khi đọc file khách hàng", e);
        }
    }

    // --- Ghi dữ liệu ra file ---
    public void saveToFile() throws CustomException {
        try (PrintWriter pw = new PrintWriter(new FileWriter("customers.txt"))) {
            for (Customer c : customers) {
                pw.println(c.toFileString());
            }
        } catch (IOException e) {
            LoggerUtil.logError("Lỗi IO khi ghi file khách hàng: " + e.getMessage());
            throw new CustomException("Không thể ghi file khách hàng", e);
        } catch (Exception e) {
            LoggerUtil.logError("Lỗi không xác định khi ghi file khách hàng: " + e.getMessage());
            throw new CustomException("Lỗi không xác định khi ghi file khách hàng", e);
        }
    }
}
