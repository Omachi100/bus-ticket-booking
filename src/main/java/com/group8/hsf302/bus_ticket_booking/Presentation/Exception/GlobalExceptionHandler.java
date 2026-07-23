package com.group8.hsf302.bus_ticket_booking.Presentation.Exception;

import com.group8.hsf302.bus_ticket_booking.Domain.Exception.*;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@ControllerAdvice
public class GlobalExceptionHandler {

    // ===== Authentication / tài khoản =====

    @ExceptionHandler(EmailAlreadyExistsException.class)
    public String handleEmailExist(
            EmailAlreadyExistsException e,
            HttpServletRequest request,
            RedirectAttributes redirectAttributes
    ) {
        redirectAttributes.addFlashAttribute(
                "errorMessage",
                e.getMessage()
        );

        String referer = request.getHeader("Referer");

        return "redirect:"
                + (referer != null
                ? referer
                : "/auth/register");
    }

    @ExceptionHandler(PasswordConfirmNotMatchException.class)
    public String handlePasswordNotMatch(
            PasswordConfirmNotMatchException e,
            HttpServletRequest request,
            RedirectAttributes redirectAttributes
    ) {
        redirectAttributes.addFlashAttribute(
                "errorMessage",
                e.getMessage()
        );

        String referer = request.getHeader("Referer");

        return "redirect:"
                + (referer != null
                ? referer
                : "/auth/register");
    }

    @ExceptionHandler(InvalidCredentialsException.class)
    public String handleInvalidCredentials(
            InvalidCredentialsException e,
            HttpServletRequest request,
            RedirectAttributes redirectAttributes
    ) {
        redirectAttributes.addFlashAttribute(
                "errorMessage",
                e.getMessage()
        );

        String referer = request.getHeader("Referer");

        return "redirect:"
                + (referer != null
                ? referer
                : "/auth/login");
    }

    @ExceptionHandler(AccountNotFoundException.class)
    public String handleAccountNotFound(
            AccountNotFoundException e,
            HttpServletRequest request,
            RedirectAttributes redirectAttributes
    ) {
        redirectAttributes.addFlashAttribute(
                "errorMessage",
                e.getMessage()
        );

        String referer = request.getHeader("Referer");

        return "redirect:"
                + (referer != null
                ? referer
                : "/home");
    }

    @ExceptionHandler(OldPasswordNotMatchException.class)
    public String handleOldPasswordNotMatch(
            OldPasswordNotMatchException e,
            HttpServletRequest request,
            RedirectAttributes redirectAttributes
    ) {
        redirectAttributes.addFlashAttribute(
                "errorMessage",
                e.getMessage()
        );

        String referer = request.getHeader("Referer");

        return "redirect:"
                + (referer != null
                ? referer
                : "/home");
    }

    // ===== Admin =====

    @ExceptionHandler(BusNotFoundException.class)
    public String handleBusNotFound(
            BusNotFoundException e,
            HttpServletRequest request,
            RedirectAttributes redirectAttributes
    ) {
        redirectAttributes.addFlashAttribute(
                "errorMessage",
                e.getMessage()
        );

        return redirectToRefererOrHome(request);
    }

    @ExceptionHandler(LicensePlateAlreadyExistsException.class)
    public String handleLicensePlateAlreadyExists(
            LicensePlateAlreadyExistsException e,
            HttpServletRequest request,
            RedirectAttributes redirectAttributes
    ) {
        redirectAttributes.addFlashAttribute(
                "errorMessage",
                e.getMessage()
        );

        return redirectToRefererOrHome(request);
    }

    @ExceptionHandler(RouteAlreadyExistsException.class)
    public String handleRouteAlreadyExists(
            RouteAlreadyExistsException e,
            HttpServletRequest request,
            RedirectAttributes redirectAttributes
    ) {
        redirectAttributes.addFlashAttribute(
                "errorMessage",
                e.getMessage()
        );

        return redirectToRefererOrHome(request);
    }

    @ExceptionHandler(RouteStationNotFound.class)
    public String handleRouteNotFound(
            RouteStationNotFound e,
            HttpServletRequest request,
            RedirectAttributes redirectAttributes
    ) {
        redirectAttributes.addFlashAttribute(
                "errorMessage",
                e.getMessage()
        );

        return redirectToRefererOrHome(request);
    }

    @ExceptionHandler(StationAlreadyExistsException.class)
    public String handleStationAlreadyExists(
            StationAlreadyExistsException e,
            HttpServletRequest request,
            RedirectAttributes redirectAttributes
    ) {
        redirectAttributes.addFlashAttribute(
                "errorMessage",
                e.getMessage()
        );

        return redirectToRefererOrHome(request);
    }

    @ExceptionHandler(StationNotFoundException.class)
    public String handleStationNotFound(
            StationNotFoundException e,
            HttpServletRequest request,
            RedirectAttributes redirectAttributes
    ) {
        redirectAttributes.addFlashAttribute(
                "errorMessage",
                e.getMessage()
        );

        return redirectToRefererOrHome(request);
    }

    // ===== Driver =====

    @ExceptionHandler(AccessDeniedException.class)
    public String handleAccessDenied(
            AccessDeniedException e,
            RedirectAttributes redirectAttributes
    ) {
        redirectAttributes.addFlashAttribute(
                "errorMessage",
                e.getMessage()
        );

        return "redirect:/home";
    }

    @ExceptionHandler(BookingDetailNotFoundException.class)
    public String handleBookingDetailNotFound(
            BookingDetailNotFoundException e,
            HttpServletRequest request,
            RedirectAttributes redirectAttributes
    ) {
        redirectAttributes.addFlashAttribute(
                "errorMessage",
                e.getMessage()
        );

        String referer = request.getHeader("Referer");

        return "redirect:"
                + (referer != null
                ? referer
                : "/driver/trips");
    }

    @ExceptionHandler(AlreadyCheckedInException.class)
    public String handleAlreadyCheckedIn(
            AlreadyCheckedInException e,
            HttpServletRequest request,
            RedirectAttributes redirectAttributes
    ) {
        redirectAttributes.addFlashAttribute(
                "errorMessage",
                e.getMessage()
        );

        String referer = request.getHeader("Referer");

        return "redirect:"
                + (referer != null
                ? referer
                : "/driver/trips");
    }

    @ExceptionHandler(IllegalStateException.class)
    public String handleIllegalState(
            IllegalStateException e,
            HttpServletRequest request,
            RedirectAttributes redirectAttributes
    ) {
        redirectAttributes.addFlashAttribute(
                "errorMessage",
                e.getMessage()
        );

        String referer = request.getHeader("Referer");

        return "redirect:"
                + (referer != null
                ? referer
                : "/driver/trips");
    }

    // ===== Customer =====

    @ExceptionHandler(TripNotFoundException.class)
    public String handleTripNotFound(
            TripNotFoundException e,
            HttpServletRequest request,
            RedirectAttributes redirectAttributes
    ) {
        redirectAttributes.addFlashAttribute(
                "errorMessage",
                e.getMessage()
        );

        String referer = request.getHeader("Referer");

        return "redirect:"
                + (referer != null
                ? referer
                : "/trips/search");
    }

    @ExceptionHandler(SeatAlreadyBookedException.class)
    public String handleSeatAlreadyBooked(
            SeatAlreadyBookedException e,
            HttpServletRequest request,
            RedirectAttributes redirectAttributes
    ) {
        redirectAttributes.addFlashAttribute(
                "errorMessage",
                "Một số ghế vừa được người khác đặt. Vui lòng chọn lại."
        );

        String referer = request.getHeader("Referer");

        return "redirect:"
                + (referer != null
                ? referer
                : "/trips/search");
    }

    @ExceptionHandler(BookingNotFoundException.class)
    public String handleBookingNotFound(
            BookingNotFoundException e,
            RedirectAttributes redirectAttributes
    ) {
        redirectAttributes.addFlashAttribute(
                "errorMessage",
                "Không tìm thấy vé"
        );

        return "redirect:/my-tickets";
    }

    @ExceptionHandler(CannotCancelBookingException.class)
    public String handleCannotCancel(
            CannotCancelBookingException e,
            RedirectAttributes redirectAttributes
    ) {
        redirectAttributes.addFlashAttribute(
                "errorMessage",
                "Vé không thể hủy vì chuyến đã khởi hành."
        );

        return "redirect:/my-tickets";
    }

    @ExceptionHandler(CannotReviewException.class)
    public String handleCannotReview(
            CannotReviewException e,
            RedirectAttributes redirectAttributes
    ) {
        redirectAttributes.addFlashAttribute(
                "errorMessage",
                e.getMessage()
        );

        return "redirect:/my-tickets";
    }

    // ===== Staff =====

    @ExceptionHandler(StaffBusinessException.class)
    public String handleStaffBusinessException(
            StaffBusinessException exception,
            HttpServletRequest request,
            RedirectAttributes redirectAttributes
    ) {
        redirectAttributes.addFlashAttribute(
                "errorMessage",
                exception.getMessage()
        );

        String message = exception.getMessage();

        if (message != null
                && (
                message.contains("đăng nhập")
                        || message.contains("quyền STAFF")
                        || message.contains("Staff hiện không khả dụng")
                        || message.contains("mã tài khoản Staff")
        )) {
            return "redirect:/auth/login";
        }

        String referer = request.getHeader("Referer");

        if (referer != null
                && referer.contains("/staff")) {
            return "redirect:" + referer;
        }

        return "redirect:/staff/dashboard";
    }

    private String redirectToRefererOrHome(
            HttpServletRequest request
    ) {
        String referer = request.getHeader("Referer");

        return "redirect:"
                + (referer != null
                ? referer
                : "/home");
    }
}