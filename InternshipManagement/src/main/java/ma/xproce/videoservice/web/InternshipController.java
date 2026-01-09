package ma.xproce.videoservice.web;

import ma.xproce.videoservice.dao.entities.Internship;
import ma.xproce.videoservice.dao.entities.Student;
import ma.xproce.videoservice.sevice.InternshipService;
import ma.xproce.videoservice.sevice.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Controller
@RequestMapping("/internships")
public class InternshipController {

    @Autowired
    private InternshipService internshipService;
    
    @Autowired
    private StudentService studentService;

    @GetMapping("/add")
    public String showAddInternshipForm(@RequestParam Integer studentId, Model model) {
        return studentService.getStudentById(studentId)
                .map(student -> {
                    Internship internship = new Internship();
                    internship.setStudent(student);
                    model.addAttribute("internship", internship);
                    model.addAttribute("student", student);
                    return "add-internship"; // Template: add-internship.html
                })
                .orElse("redirect:/students");
    }

    @PostMapping("/add")
    public String addInternship(@ModelAttribute Internship internship,
                               @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
                               @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
                               @RequestParam(required = false) MultipartFile reportFile,
                               RedirectAttributes redirectAttributes) {
        try {
            // Définir les dates
            internship.setStartDate(startDate);
            internship.setEndDate(endDate);
            
            // Gérer l'upload du fichier rapport (si fourni)
            if (reportFile != null && !reportFile.isEmpty()) {
                try {
                    // Créer le dossier uploads s'il n'existe pas
                    String uploadDir = "uploads/reports";
                    Path uploadPath = Paths.get(uploadDir);
                    if (!Files.exists(uploadPath)) {
                        Files.createDirectories(uploadPath);
                    }
                    
                    // Générer un nom de fichier unique pour éviter les conflits
                    String originalFileName = reportFile.getOriginalFilename();
                    String fileExtension = originalFileName != null && originalFileName.contains(".") 
                        ? originalFileName.substring(originalFileName.lastIndexOf(".")) 
                        : "";
                    String uniqueFileName = UUID.randomUUID().toString() + fileExtension;
                    
                    // Sauvegarder le fichier
                    Path filePath = uploadPath.resolve(uniqueFileName);
                    Files.copy(reportFile.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);
                    
                    // Stocker le chemin relatif dans la base de données
                    internship.setReportFilePath(uploadDir + "/" + uniqueFileName);
                } catch (IOException e) {
                    redirectAttributes.addFlashAttribute("error", 
                        "Erreur lors de l'upload du fichier: " + e.getMessage());
                    return "redirect:/internships/add?studentId=" + internship.getStudent().getId();
                }
            }
            
            // Utiliser saveInternship qui gère automatiquement création (id null) ou modification (id non null)
            internshipService.saveInternship(internship);
            redirectAttributes.addFlashAttribute("success", 
                "Stage sauvegardé avec succès!");
            
            return "redirect:/students/" + internship.getStudent().getId() + "/my-stages";
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/internships/add?studentId=" + internship.getStudent().getId();
        }
    }

    @GetMapping("/student/{studentId}")
    public String getInternshipsByStudent(@PathVariable Integer studentId, Model model) {
        return studentService.getStudentById(studentId)
                .map(student -> {
                    List<Internship> internships = internshipService.getInternshipsByStudentId(studentId);
                    model.addAttribute("student", student);
                    model.addAttribute("internships", internships);
                    return "student-stages"; // Template: student-stages.html
                })
                .orElse("redirect:/students");
    }

    @GetMapping("/edit/{id}")
    public String showEditInternshipForm(@PathVariable Integer id, Model model) {
        return internshipService.getInternshipById(id)
                .map(internship -> {
                    model.addAttribute("internship", internship);
                    model.addAttribute("student", internship.getStudent());
                    return "edit-internship"; // Template: edit-internship.html
                })
                .orElse("redirect:/students");
    }

    @PostMapping("/edit")
    public String updateInternship(@ModelAttribute Internship internship,
                                  @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
                                  @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
                                  RedirectAttributes redirectAttributes) {
        try {
            internship.setStartDate(startDate);
            internship.setEndDate(endDate);
            // Utiliser saveInternship qui gère automatiquement création (id null) ou modification (id non null)
            internshipService.saveInternship(internship);
            redirectAttributes.addFlashAttribute("success", 
                "Stage sauvegardé avec succès!");
            
            return "redirect:/students/" + internship.getStudent().getId() + "/stages";
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/internships/edit/" + internship.getId();
        }
    }

    @PostMapping("/{id}/note")
    public String updateInternshipNote(@PathVariable Integer id,
                                      @RequestParam Double note,
                                      @RequestParam(required = false) Integer studentId,
                                      RedirectAttributes redirectAttributes) {
        try {
            internshipService.updateInternshipNote(id, note);
            redirectAttributes.addFlashAttribute("success", 
                "Note mise à jour avec succès!");
            
            if (studentId != null) {
                return "redirect:/students/" + studentId + "/stages";
            }
            return "redirect:/internships/edit/" + id;
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/internships/edit/" + id;
        }
    }

    @PostMapping("/{id}/approve")
    public String approveAndGradeInternship(@PathVariable Integer id,
                                           @RequestParam Double note,
                                           @RequestParam(required = false) Integer studentId,
                                           RedirectAttributes redirectAttributes) {
        try {
            internshipService.approveAndGradeInternship(id, note);
            redirectAttributes.addFlashAttribute("success", 
                "Stage approuvé et note enregistrée avec succès!");
            
            if (studentId != null) {
                return "redirect:/students/" + studentId + "/stages";
            }
            return "redirect:/students";
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            if (studentId != null) {
                return "redirect:/students/" + studentId + "/stages";
            }
            return "redirect:/students";
        }
    }

    @PostMapping("/{id}/disapprove")
    public String disapproveInternship(@PathVariable Integer id,
                                      @RequestParam String remarque,
                                      @RequestParam(required = false) Integer studentId,
                                      RedirectAttributes redirectAttributes) {
        try {
            internshipService.disapproveInternship(id, remarque);
            redirectAttributes.addFlashAttribute("success", 
                "Stage désapprouvé. L'étudiant a été notifié.");
            
            if (studentId != null) {
                return "redirect:/students/" + studentId + "/stages";
            }
            return "redirect:/students";
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            if (studentId != null) {
                return "redirect:/students/" + studentId + "/stages";
            }
            return "redirect:/students";
        }
    }

    @PostMapping("/{id}/company")
    public String updateInternshipCompany(@PathVariable Integer id,
                                         @RequestParam String company,
                                         @RequestParam(required = false) Integer studentId,
                                         RedirectAttributes redirectAttributes) {
        try {
            internshipService.updateInternshipCompany(id, company);
            redirectAttributes.addFlashAttribute("success", 
                "Nom de l'entreprise mis à jour avec succès!");
            
            if (studentId != null) {
                return "redirect:/students/" + studentId + "/stages";
            }
            return "redirect:/internships/edit/" + id;
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/internships/edit/" + id;
        }
    }

    @PostMapping("/{id}/update")
    public String updateInternship(@PathVariable Integer id,
                                  @RequestParam(required = false) String company,
                                  @RequestParam(required = false) Double note,
                                  @RequestParam(required = false) Integer studentId,
                                  RedirectAttributes redirectAttributes) {
        try {
            internshipService.updateInternship(id, company, note);
            redirectAttributes.addFlashAttribute("success", 
                "Stage mis à jour avec succès!");
            
            if (studentId != null) {
                return "redirect:/students/" + studentId + "/stages";
            }
            return "redirect:/internships/edit/" + id;
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/internships/edit/" + id;
        }
    }

    @GetMapping("/delete/{id}")
    public String deleteInternship(@PathVariable Integer id,
                                  @RequestParam(required = false) Integer studentId,
                                  RedirectAttributes redirectAttributes) {
        try {
            Internship internship = internshipService.getInternshipById(id)
                    .orElseThrow(() -> new RuntimeException("Stage non trouvé"));
            
            Integer studentIdToRedirect = studentId != null ? studentId : internship.getStudent().getId();
            
            internshipService.deleteInternship(id);
            redirectAttributes.addFlashAttribute("success", 
                "Stage supprimé avec succès!");
            
            return "redirect:/students/" + studentIdToRedirect + "/stages";
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/students";
        }
    }

    @GetMapping("/student/edit/{id}")
    public String showEditInternshipFormStudent(@PathVariable Integer id, Model model) {
        return internshipService.getInternshipById(id)
                .map(internship -> {
                    model.addAttribute("internship", internship);
                    model.addAttribute("student", internship.getStudent());
                    return "edit-internship-student"; // Template: edit-internship-student.html
                })
                .orElse("redirect:/students");
    }

    @PostMapping("/student/edit")
    public String updateInternshipStudent(@ModelAttribute Internship internship,
                                         @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
                                         @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
                                         @RequestParam(required = false) MultipartFile reportFile,
                                         RedirectAttributes redirectAttributes) {
        try {
            // Récupérer le stage existant pour préserver les données que l'étudiant ne peut pas modifier
            Internship existingInternship = internshipService.getInternshipById(internship.getId())
                    .orElseThrow(() -> new RuntimeException("Stage non trouvé"));
            
            // Mettre à jour les dates
            internship.setStartDate(startDate);
            internship.setEndDate(endDate);
            
            // Préserver la note (seul le professeur peut la modifier)
            internship.setNote(existingInternship.getNote());
            
            // Gérer l'upload du fichier rapport (si fourni)
            if (reportFile != null && !reportFile.isEmpty()) {
                try {
                    // Créer le dossier uploads s'il n'existe pas
                    String uploadDir = "uploads/reports";
                    Path uploadPath = Paths.get(uploadDir);
                    if (!Files.exists(uploadPath)) {
                        Files.createDirectories(uploadPath);
                    }
                    
                    // Générer un nom de fichier unique pour éviter les conflits
                    String originalFileName = reportFile.getOriginalFilename();
                    String fileExtension = originalFileName != null && originalFileName.contains(".") 
                        ? originalFileName.substring(originalFileName.lastIndexOf(".")) 
                        : "";
                    String uniqueFileName = UUID.randomUUID().toString() + fileExtension;
                    
                    // Sauvegarder le fichier
                    Path filePath = uploadPath.resolve(uniqueFileName);
                    Files.copy(reportFile.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);
                    
                    // Stocker le chemin relatif dans la base de données
                    internship.setReportFilePath(uploadDir + "/" + uniqueFileName);
                    
                    // Supprimer l'ancien fichier si nécessaire
                    if (existingInternship.getReportFilePath() != null) {
                        try {
                            Path oldFilePath = Paths.get(existingInternship.getReportFilePath());
                            Files.deleteIfExists(oldFilePath);
                        } catch (IOException e) {
                            // Ignorer les erreurs de suppression de l'ancien fichier
                        }
                    }
                } catch (IOException e) {
                    redirectAttributes.addFlashAttribute("error", 
                        "Erreur lors de l'upload du fichier: " + e.getMessage());
                    return "redirect:/internships/student/edit/" + internship.getId();
                }
            } else {
                // Si aucun nouveau fichier n'est fourni, garder l'ancien
                internship.setReportFilePath(existingInternship.getReportFilePath());
            }
            
            // Sauvegarder les modifications
            internshipService.saveInternship(internship);
            redirectAttributes.addFlashAttribute("success", 
                "Stage modifié avec succès!");
            
            return "redirect:/students/" + internship.getStudent().getId() + "/my-stages";
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/internships/student/edit/" + internship.getId();
        }
    }

    @GetMapping("/reports/view/{filename:.+}")
    public ResponseEntity<Resource> viewReport(@PathVariable String filename) {
        try {
            Path filePath = Paths.get("uploads/reports").resolve(filename).normalize();
            Resource resource = new UrlResource(filePath.toUri());
            
            if (resource.exists() && resource.isReadable()) {
                return ResponseEntity.ok()
                        .contentType(MediaType.APPLICATION_PDF)
                        .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + resource.getFilename() + "\"")
                        .body(resource);
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (MalformedURLException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/reports/download/{filename:.+}")
    public ResponseEntity<Resource> downloadReport(@PathVariable String filename) {
        try {
            Path filePath = Paths.get("uploads/reports").resolve(filename).normalize();
            Resource resource = new UrlResource(filePath.toUri());
            
            if (resource.exists() && resource.isReadable()) {
                return ResponseEntity.ok()
                        .contentType(MediaType.APPLICATION_PDF)
                        .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + resource.getFilename() + "\"")
                        .body(resource);
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (MalformedURLException e) {
            return ResponseEntity.badRequest().build();
        }
    }
}

