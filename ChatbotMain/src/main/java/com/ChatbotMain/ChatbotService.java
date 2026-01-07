package com.ChatbotMain;

import org.springframework.stereotype.Service;

@Service
public class ChatbotService {

    public String getResponse(String userInput) {
        userInput = userInput.toLowerCase().trim();

        // -------------------------
        // SUPPORTED KEYWORDS
        // -------------------------
        if (userInput.equals("hello") || userInput.equals("hi")) {
            return "Hello! 👋 How can I assist you today?";
        }

        else if (userInput.equals("placements")) {
            return "Several companies conduct Placement Drives at our campus.<br>" +
                    "For Placement details, visit:<br>" +
                    "<a href='https://www.msajce-edu.in/placement.php' target='_blank'>Placement Portal</a>";
        }

        else if (userInput.equals("courses")) {
            return "Our college offers the following programs:<br>" +
                    "• B.E<br>• B.Tech<br>• M.E";
        }

        else if (userInput.equals("location")) {
            return "We’re located inside SIPCOT IT Park, Siruseri, Chennai.<br><br>" +
                    "📍 Google Maps:<br> <a href='https://maps.app.goo.gl/BJXx68uW4wT8uzzA8' target='_blank'>Open Map</a>";
        }

        else if (userInput.equals("admission") || userInput.equals("admissions")) {
            return "Admissions are open before the commencement of semester exams.<br><br>" +
                    "👉 Apply here:<br> <a href='https://www.msajce-edu.in/admission.php' target='_blank'>Click Here</a>";
        }

        else if (userInput.equals("contact")) {
            return "You can reach our college using the details below:<br><br>" +
                    "📧 Email: <a href='mailto:info@msajce-edu.in'>info@msajce-edu.in</a><br>" +
                    "📞 Phone: <a href='tel:+91 99400 04500'>+91 99400 04500</a><br>" +
                    "🌐 Website: <a href='https://www.msajce-edu.in' target='_blank'>www.msajce-edu.in</a>";
        }

        // -------------------------
        // DEFAULT MESSAGE FOR WRONG INPUTS
        // -------------------------
        else {
            return "I didn’t understand that 🤔<br><br>" +
                    "Please use one of these keywords only:<br><br>" +
                    "• placements<br>" +
                    "• courses<br>" +
                    "• location<br>" +
                    "• admission<br>" +
                    "• contact<br><br>" +
                    "Example: type <b>placements</b> instead of “how are placements here?”";
        }
    }
}
