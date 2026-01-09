package ma.xproce.videoservice.web;

import ma.xproce.videoservice.dao.entities.AcademicYear;
import ma.xproce.videoservice.dao.entities.Internship;
import ma.xproce.videoservice.dao.entities.Student;
import ma.xproce.videoservice.sevice.InternshipService;
import ma.xproce.videoservice.sevice.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentService studentService;
    
    @Autowired
    private InternshipService internshipService;

    @GetMapping("/year/{year}")
    public String getStudentsByYear(@PathVariable String year, Model model) {
        try {
            AcademicYear academicYear = AcademicYear.valueOf(year.toUpperCase());
            List<Student> students = studentService.getStudentsByYear(academicYear);
            
            model.addAttribute("students", students);
            model.addAttribute("selectedYear", year);
            model.addAttribute("years", AcademicYear.values());
            
            return "students-list"; // Template: students-list.html
        } catch (IllegalArgumentException e) {
            model.addAttribute("error", "Année invalide: " + year);
            return "redirect:/years";
        }
    }

    @GetMapping("/add")
    public String showAddStudentForm(@RequestParam(required = false) String year, Model model) {
        Student student = new Student();
        model.addAttribute("student", student);
        model.addAttribute("years", AcademicYear.values());
        if (year != null) {
            model.addAttribute("selectedYear", year);
        }
        return "add-student"; // Template: add-student.html
    }

    @PostMapping("/add")
    public String addStudent(@ModelAttribute Student student, 
                           @RequestParam(required = false) String returnYear,
                           RedirectAttributes redirectAttributes) {
        try {
            // Utiliser saveStudent qui gère automatiquement création (id null) ou modification (id non null)
            studentService.saveStudent(student);
            redirectAttributes.addFlashAttribute("success", 
                "Étudiant " + student.getName() + " ajouté avec succès!");
            
            // Rediriger vers la liste de l'année si spécifiée
            if (returnYear != null && !returnYear.isEmpty()) {
                return "redirect:/students/year/" + returnYear;
            }
            return "redirect:/students/year/" + student.getYear();
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/students/add?year=" + (returnYear != null ? returnYear : "");
        }
    }

    @GetMapping("/edit/{id}")
    public String showEditStudentForm(@PathVariable Integer id, Model model) {
        return studentService.getStudentById(id)
                .map(student -> {
                    model.addAttribute("student", student);
                    model.addAttribute("years", AcademicYear.values());
                    return "edit-student"; // Template: edit-student.html
                })
                .orElse("redirect:/students");
    }

    @PostMapping("/edit")
    public String updateStudent(@ModelAttribute Student student, 
                               RedirectAttributes redirectAttributes) {
        try {
            // Utiliser saveStudent qui gère automatiquement création (id null) ou modification (id non null)
            studentService.saveStudent(student);
            redirectAttributes.addFlashAttribute("success", 
                "Étudiant " + student.getName() + " modifié avec succès!");
            return "redirect:/students/year/" + student.getYear();
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/students/edit/" + student.getId();
        }
    }

    @GetMapping("/delete/{id}")
    public String deleteStudent(@PathVariable Integer id, 
                               @RequestParam(required = false) String year,
                               RedirectAttributes redirectAttributes) {
        try {
            Student student = studentService.getStudentById(id)
                    .orElseThrow(() -> new RuntimeException("Étudiant non trouvé"));
            
            String studentName = student.getName();
            String studentYear = student.getYear().toString();
            
            studentService.deleteStudent(id);
            redirectAttributes.addFlashAttribute("success", 
                "Étudiant " + studentName + " supprimé avec succès!");
            
            // Rediriger vers la liste de l'année
            return "redirect:/students/year/" + (year != null ? year : studentYear);
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/students/year/" + (year != null ? year : "IAGI1");
        }
    }

    @GetMapping("/{id}/stages")
    public String viewStudentStages(@PathVariable Integer id, Model model) {
        return studentService.getStudentById(id)
                .map(student -> {
                    // Charger les stages de l'étudiant
                    List<Internship> internships = internshipService.getInternshipsByStudentId(id);
                    model.addAttribute("student", student);
                    model.addAttribute("internships", internships);
                    return "student-stages"; // Template: student-stages.html
                })
                .orElse("redirect:/students");
    }

    @GetMapping("/{id}/my-stages")
    public String viewMyStages(@PathVariable Integer id, Model model) {
        return studentService.getStudentById(id)
                .map(student -> {
                    // Charger les stages de l'étudiant
                    List<Internship> internships = internshipService.getInternshipsByStudentId(id);
                    model.addAttribute("student", student);
                    model.addAttribute("internships", internships);
                    return "my-internships"; // Template: my-internships.html
                })
                .orElse("redirect:/students");
    }
}

