package com.busbooking.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.busbooking.dto.BookingDto;
import com.busbooking.dto.PassengerDto;
import com.busbooking.dto.SignUpRequestDto;
import com.busbooking.entity.BusBooking;
import com.busbooking.entity.Customer;
import com.busbooking.entity.Passenger;
import com.busbooking.entity.Role;
import com.busbooking.entity.RolePk;
import com.busbooking.entity.RouteSchedule;
import com.busbooking.entity.User;
import com.busbooking.repo.BusBookingRepo;
import com.busbooking.repo.CustomerRepo;
import com.busbooking.repo.PassengerRepo;
import com.busbooking.repo.RoleRepo;
import com.busbooking.repo.RouteScheduleRepo;
import com.busbooking.repo.UserRepo;
import com.cg.exception.CustomerNotFoundException;
import com.cg.exception.InvalidBookingException;
import com.cg.exception.ScheduleNotFoundException;
import com.cg.exception.SeatNotAvailableException;

@Service
public class BusBookingServiceImpl implements BusBookingService{

    @Autowired
    private BusBookingRepo bookingRepo;

    @Autowired
    private PassengerRepo passengerRepo;

    @Autowired
    private CustomerRepo customerRepo;
	
	@Autowired
	private RouteScheduleRepo repo;
	
	@Autowired
	private UserRepo userRepo;
	
	@Autowired
	private RoleRepo roleRepo;
	
//    @Autowired
//    private PasswordEncoder passwordEncoder;
	
	
	@Override
	public List<RouteSchedule> getSchedules(String src, String dest, LocalDate dt) {
		
		return repo.getSchedules(src,dest,dt);
		
	}
	
	@Override
	public BusBooking bookBus(BookingDto dto) {
		
		if(dto.getPassenger()==null || dto.getPassenger().isEmpty()) {
			throw new InvalidBookingException("At least One Passenger is Required for Bus Booking.");
		}
		
		Customer customer=customerRepo.findById(dto.getCustId()).orElseThrow(()-> 
		new CustomerNotFoundException("customer Not found with this id"+dto.getCustId()));
		
		RouteSchedule schedule=repo.findById(dto.getSchId()).orElseThrow(()-> new ScheduleNotFoundException("schedule not found with this id "+dto.getSchId()));
		
		if(dto.getPassenger().size()>schedule.getAvlSeats()) {
			throw new SeatNotAvailableException("Enough seats are not available");
		}
		
		BusBooking booking=new BusBooking();
		
		booking.setBookingDt(dto.getBookingDt());
		booking.setBookingStatus("CONFIRMED");
		booking.setCustomer(customer);
		booking.setSchedule(schedule);
		BusBooking savedBooking=bookingRepo.save(booking);
		
		for(PassengerDto p:dto.getPassenger()) {
			Passenger passenger=new Passenger();
			passenger.setBusBooking(savedBooking);
			passenger.setPassengerName(p.getName());
			passenger.setPassengerAge(p.getAge());
			passenger.setSeatNo(p.getSeatNo());
			passengerRepo.save(passenger);
		}
		
		schedule.setAvlSeats(schedule.getAvlSeats()-dto.getPassenger().size());
		
		if(schedule.getAvlSeats()==0) {
			schedule.setSchStatus("FULL");
		}
		
		repo.save(schedule);
		
		return savedBooking;
	}

	@Override
	public String signup(SignUpRequestDto dto) {
		
		
		// 🔥 1. Check username already exists
        if (userRepo.existsById(dto.getUserName())) {
            throw new RuntimeException("Username already exists");
        }

     
        // 🔥 3. Encrypt password
//        String encodedPassword = passwordEncoder.encode(dto.getPassword());

        // 🔥 4. Save into USERS table
        User user = new User();
        user.setUserName(dto.getUserName());
        user.setPassword(dto.getPassword());
        user.setEnabled(true);
        userRepo.save(user);

        RolePk pk = new RolePk();
        pk.setUserName(dto.getUserName());
        pk.setRoleName("ROLE_USER");

        Role role = new Role();
        role.setKey(pk);

        roleRepo.save(role);
        
        
        // 🔥 6. Save into CUSTOMER table
        Customer customer = new Customer();
        customer.setCustName(dto.getName());
        customer.setPhoneNo(dto.getPhoneNo());
        customer.setUsername(dto.getUserName());
        customerRepo.save(customer);
		
		
		
		
		
		return "Customer Added with userName "+dto.getUserName();
	}

}
