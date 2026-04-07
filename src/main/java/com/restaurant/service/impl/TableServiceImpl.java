package com.restaurant.service.impl;

import com.restaurant.dao.TableDAO;
import com.restaurant.dao.impl.TableDAOImpl;
import com.restaurant.model.entity.DiningTable;
import com.restaurant.model.enumtype.TableStatus;
import com.restaurant.service.TableService;

import java.util.List;

/**
 * Triển khai các nghiệp vụ quản lý Bàn ăn.
 */
public class TableServiceImpl implements TableService {
    private TableDAO tableDAO = new TableDAOImpl();

    /** Thêm bàn mới với số hiệu và sức chứa */
    @Override
    public void addTable(String tableNo, Integer capacity) {
        tableDAO.save(new DiningTable(tableNo, capacity));
    }

    /** Cập nhật trạng thái của bàn (Trống, Đang ăn, vv) */
    @Override
    public void updateTableStatus(Long tableId, TableStatus status) {
        DiningTable table = tableDAO.findById(tableId);
        if (table != null) {
            table.setStatus(status);
            tableDAO.update(table);
        }
    }

    /** Lấy danh sách toàn bộ các bàn ăn */
    @Override
    public List<DiningTable> getAllTables() {
        return tableDAO.findAll();
    }

    /** Tìm kiếm thông tin bàn ăn theo mã ID */
    @Override
    public DiningTable getTableById(Long id) {
        return tableDAO.findById(id);
    }

    /** Xóa vĩnh viễn bàn ăn khỏi cơ sở dữ liệu */
    @Override
    public void deleteTable(Long id) {
        tableDAO.delete(id);
    }
}
