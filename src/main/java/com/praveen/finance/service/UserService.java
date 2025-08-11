package com.praveen.finance.service;

import com.praveen.finance.model.AllDetails;
import com.praveen.finance.model.Payments;
import com.praveen.finance.model.Receivables;
import com.praveen.finance.model.User;
import com.praveen.finance.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Objects;

@Service
public class UserService {
    // This service can be used to manage user-related operations
    // For example, fetching user details, updating user information, etc.

    private final UserRepository userRepository;
    private final PaymentsService paymentsService;
    private final ReceivablesService receivablesService;

    @Autowired
    public UserService(UserRepository userRepository, PaymentsService paymentsService, ReceivablesService receivablesService) {
        this.userRepository = userRepository;
        this.paymentsService = paymentsService;
        this.receivablesService = receivablesService;
    }
    // Placeholder for user-related methods
    // public User getUserById(String id) { ... }
    // public void updateUser(User user) { ... }
    // public void deleteUser(String id) { ... }

    public User getUserById(Integer id) {
        return userRepository.findById(id).orElse(null);
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public User createUser(String name, Long phone, String address, String reference, String status) {
        User user = new User();
        user.setName(name);
        user.setAddress(address);
        user.setPhone(phone);
        user.setReference(reference);
        user.setStatus(status);
        return userRepository.save(user);
    }

    public AllDetails fetchPaymentsAndInterestByUserId(Integer userId) {
        User user = getUserById(userId);
        Payments payments = paymentsService.getPaymentsByUserId(userId);
        Receivables receivables = receivablesService.getReceivablesByUserId(userId);

        String dateStr = payments.getDate();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate date = LocalDate.parse(dateStr, formatter);
        String targetDateOfInterest = String.valueOf(ChronoUnit.DAYS.between(date,LocalDate.now()));
        Double principalAmount = payments.getAmount();
        Double receivableAmount = receivables.getAmountPaid();
        Double interestToBePaidAsPerOriginalPrincipal = (principalAmount * payments.getInterestRate() * 12) / 100;
        double interestToBePaid;
        if(Objects.nonNull(receivableAmount) && receivableAmount > 0) {
            LocalDate receivableDate = LocalDate.parse(receivables.getAmountPaidDate(), formatter);
            interestToBePaid = ((principalAmount + (interestToBePaidAsPerOriginalPrincipal - receivableAmount)) * payments.getInterestRate() * (ChronoUnit.MONTHS.between(LocalDate.now(),receivableDate))) / 100;
        }
        else if(LocalDate.now().isAfter(date.plusYears(1))) {
            long i=1;
            double principalAmountToBePaid = principalAmount;
            while(date.plusYears(i).isAfter(LocalDate.now())){
                principalAmountToBePaid += (principalAmountToBePaid * payments.getInterestRate() * 12) / 100;
                i++;
            }
            interestToBePaid = (principalAmountToBePaid * payments.getInterestRate() * (ChronoUnit.MONTHS.between(LocalDate.now(), date.plusYears(--i)))) / 100;
        }
        else {
            interestToBePaid = (principalAmount * payments.getInterestRate() * (ChronoUnit.MONTHS.between(date, LocalDate.now()))) / 100;
        }
        return new AllDetails(user, payments, receivables, interestToBePaid, targetDateOfInterest);
    }
}
