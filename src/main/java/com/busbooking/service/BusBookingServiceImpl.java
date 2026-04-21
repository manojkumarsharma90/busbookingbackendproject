package com.busbooking.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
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
import com.busbooking.exception.CustomerNotFoundException;
import com.busbooking.exception.InvalidBookingException;
import com.busbooking.exception.ScheduleNotFoundException;
import com.busbooking.exception.SeatNotAvailableException;
import com.busbooking.exception.UserNameAlreadyExistException;
import com.busbooking.repo.BusBookingRepo;
import com.busbooking.repo.CustomerRepo;
import com.busbooking.repo.PassengerRepo;
import com.busbooking.repo.RoleRepo;
import com.busbooking.repo.RouteScheduleRepo;
import com.busbooking.repo.UserRepo;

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
	
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    
   
	
	
	@Override
	public List<RouteSchedule> getSchedules(String src, String dest, LocalDate dt) {
		
		validateTravelDate(dt);
		
		return repo.getSchedules(src,dest,dt);
		
	}
	
	@Override
	public BusBooking bookBus(BookingDto dto) {
		
		
		
		
		if(dto.getPassenger()==null || dto.getPassenger().isEmpty()) {
			throw new InvalidBookingException("At least One Passenger is Required for Bus Booking.");
			
		}
		
		  Authentication auth = SecurityContextHolder.getContext().getAuthentication(); // change in this code done by me 
		    String username = auth.getName();
		
		Customer customer = customerRepo.findByUsername(username)
			    .orElseThrow(() -> new CustomerNotFoundException("Customer not found"));
		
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
            throw new UserNameAlreadyExistException("Username already exists");
        }

     
      
        // 🔥 4. Save into USERS table
        User user = new User();
        user.setUserName(dto.getUserName());
        user.setPassword(passwordEncoder.encode(dto.getPassword())); 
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

	@Override
	public RouteSchedule getSchedulebyId(Integer id) {
		return repo.findById(id).orElseThrow(()->new ScheduleNotFoundException("schedule not found"));
	}
	
	public List<String> getBookedSeats(Integer scheduleId) {
	    return passengerRepo.findBookedSeatsByScheduleId(scheduleId);
	}

	
	@Override
	public List<BusBooking> getBookingByCustomer(Integer custId) {
		
		
		return bookingRepo.findByCustomerCustId( custId);
	}
	
	
	public Integer getCustomerId() {
		  Authentication auth = SecurityContextHolder.getContext().getAuthentication(); // change in this code done by me 
		    String username = auth.getName();
		return customerRepo.getCustomerId(username);
	}

	@Override
	public void validateTravelDate(LocalDate travelDate) {
		  LocalDate today = LocalDate.now();

		    if (travelDate.isBefore(today)) {
		        throw new IllegalArgumentException("Travel date cannot be in the past");
		    }
		
	}

}
