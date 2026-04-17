package com.wipro.hospital.dao;
import com.wipro.hospital.bean.*;
import com.wipro.hospital.util.*;

import java.sql.*;
import java.util.*;
import java.sql.Date;

public class AppointmentDao {
    public int addAppointment(AppointmentBean appointment) {
        int status = 0;
        try (Connection con = HospitalUtil.getConnection()) {
            String sql = "INSERT INTO appointment VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, appointment.getAppointmentId());
            ps.setInt(2, appointment.getPatientId());
            ps.setInt(3, appointment.getDoctorId());
            ps.setDate(4, Date.valueOf(appointment.getDate()));
            status = ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
        return status;
    }

    public List<AppointmentBean> getAllAppointments() {
        List<AppointmentBean> list = new ArrayList<>();
        try (Connection con = HospitalUtil.getConnection()) {
            ResultSet rs = con.createStatement().executeQuery("SELECT * FROM appointment");
            while (rs.next()) {
                list.add(new AppointmentBean(
                    rs.getInt(1), rs.getInt(2), rs.getInt(3),
                    rs.getDate(4).toLocalDate()
                ));
            }
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }
}
