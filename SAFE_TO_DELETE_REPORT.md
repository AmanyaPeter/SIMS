# SIMS2 Project - Safe-to-Delete Analysis Report
**Date:** October 29, 2025  
**Analysis Type:** Dependency & Usage Analysis  
**Purpose:** Identify unused files that may be safely deleted

---

## ⚠️ IMPORTANT: READ BEFORE DELETING ANYTHING

**CRITICAL WARNINGS:**
1. 🔴 **Create a full backup** before deleting ANY files
2. 🔴 **Test the application** after any deletions
3. 🔴 **Verify in your IDE** that deletions don't break builds
4. 🔴 **Use version control** (git commit before deletion)
5. 🔴 This report is based on static code analysis - runtime dependencies may exist

---

## 📊 EXECUTIVE SUMMARY

| Category | Total Files | Unused | Safe to Delete | Notes |
|----------|-------------|--------|----------------|-------|
| Java Classes | 51 | 7 | 5 | 2 are test files |
| Resource Files | 3 | 1 | 0 | 1 is generated |
| JAR Libraries | 10 | 0 | 0 | All in use |
| Markdown Docs | 13 | N/A | N/A | User decision |

---

## 🗑️ CATEGORY 1: UNUSED JAVA CLASSES (Likely Safe to Delete)

### High Confidence - Safe to Delete

#### 1. NewClass.java ✅ SAFE TO DELETE
**Path:** `src/NewClass.java`  
**Reason:** Empty class with no implementation  
**References:** None found  
**Risk Level:** ⭐ Very Low

```java
public class NewClass {
    // Empty class - likely created by accident
}
```

**Recommendation:** DELETE - This is clearly a placeholder/accident

---

#### 2. Admin2.java ⚠️ PROBABLY SAFE
**Path:** `src/Admin2.java`  
**Type:** JFrame (NetBeans GUI Builder form)  
**Reason:** Only referenced in its own `main()` method  
**References:** Self-reference only (line 87 in own file)  
**Risk Level:** ⭐⭐ Low  
**Components:** JTabbedPane with one empty panel

**Code Evidence:**
```java
// Only usage found:
java.awt.EventQueue.invokeLater(() -> new Admin2().setVisible(true));
```

**Recommendation:** Probably safe to DELETE if this was just a test form  
**Caution:** Verify it's not launched externally or via reflection

---

#### 3. Design.java ⚠️ PROBABLY SAFE
**Path:** `src/Design.java`  
**Type:** JFrame (NetBeans GUI Builder form - EMPTY)  
**Reason:** Only referenced in its own `main()` method, no components  
**References:** Self-reference only (line 68 in own file)  
**Risk Level:** ⭐⭐ Low  
**Components:** None - completely empty frame

**Code Evidence:**
```java
// Only usage found:
java.awt.EventQueue.invokeLater(() -> new Design().setVisible(true));
```

**Recommendation:** Probably safe to DELETE - appears to be an unused template  
**Caution:** Verify it's not a placeholder for future development

---

#### 4. Project_Upload.java ⚠️ PROBABLY SAFE
**Path:** `src/Project_Upload.java`  
**Type:** JFrame (NetBeans GUI Builder form)  
**Reason:** Only referenced in its own `main()` method  
**References:** Self-reference only (line 188 in own file)  
**Risk Level:** ⭐⭐ Low  
**Components:** Form with upload fields and table  
**Note:** Replaced by `ProjectUploadPanel.java` which is actively used

**Code Evidence:**
```java
// Only usage found:
java.awt.EventQueue.invokeLater(() -> new Project_Upload().setVisible(true));
```

**Recommendation:** Probably safe to DELETE - superseded by ProjectUploadPanel  
**Caution:** Compare functionality with ProjectUploadPanel first

---

#### 5. CellHeights.java ⚠️ TEST FILE
**Path:** `src/CellHeights.java`  
**Type:** Standalone test/demo class  
**Reason:** PDF generation test - only has main() method  
**References:** None found outside own file  
**Risk Level:** ⭐⭐ Low  
**Purpose:** Generates `HitTable.pdf` as a test  
**Dependencies:** Uses iText library

**Code Evidence:**
```java
public static void main (String args []) throws DocumentException, IOException {
    // Generates HitTable.pdf demonstration
}
```

**Recommendation:** Safe to DELETE if you don't need the test  
**Caution:** Keep if you're learning iText or need the example  
**Note:** This file generates `HitTable.pdf` in project root

---

### Medium Confidence - Verify Before Deleting

#### 6. Certificates.java ⚠️ VERIFY FIRST
**Path:** `src/Certificates.java`  
**Type:** JPanel (NetBeans GUI Builder form)  
**Reason:** No instantiations found  
**References:** None found  
**Risk Level:** ⭐⭐⭐ Medium  
**Components:** JLabel, JTable, JButton ("Download Selected")  
**Note:** Replaced by `CertificatesPanel.java` which IS used

**Recommendation:** VERIFY not used, then probably safe to delete  
**Caution:** May be instantiated via reflection or dynamically  
**Alternative:** Archive instead of delete

---

#### 7. Notifications.java ⚠️ VERIFY FIRST
**Path:** `src/Notifications.java`  
**Type:** JPanel (NetBeans GUI Builder form)  
**Reason:** No instantiations found  
**References:** None found  
**Risk Level:** ⭐⭐⭐ Medium  
**Components:** JLabel, JTable, JButton ("Mark as Read")  
**Note:** Replaced by `NotificationsPanel.java` which IS used

**Recommendation:** VERIFY not used, then probably safe to delete  
**Caution:** May be instantiated via reflection or dynamically  
**Alternative:** Archive instead of delete

---

## ⚡ CATEGORY 2: DUPLICATE CLASSES (DO NOT DELETE - Both Used!)

### ❌ DO NOT DELETE - Both Versions Are Used

The following classes exist in TWO locations and **BOTH ARE ACTIVELY USED**:

#### AdminDashboard (TWO versions)
1. **src/AdminDashboard.java** 
   - Used by: `LOGIN.java` (line 202)
   - Architecture: Older UI, uses panels from default package
   
2. **src/view/AdminDashboard.java** (package: view)
   - Used by: `view/LoginView.java` (line 201)
   - Architecture: Newer UI, uses dao/model packages

**Status:** ❌ DO NOT DELETE - Keep both or refactor carefully

---

#### StudentDashboard (TWO versions)
1. **src/StudentDashboard.java**
   - Used by: `LOGIN.java` (line 207)
   - Architecture: Older UI
   
2. **src/view/StudentDashboard.java** (package: view)
   - Used by: `view/LoginView.java` (line 207)
   - Architecture: Newer UI with constructor parameter

**Status:** ❌ DO NOT DELETE - Keep both or refactor carefully

---

#### Model/DAO Classes (MULTIPLE duplicates)
**Duplicate Pattern:** Classes in `src/` vs `dao/` or `model/` packages

All of these have **TWO versions** that are BOTH used:
- User (src/User.java vs model/User.java)
- Project (src/Project.java vs model/Project.java)
- UserDAO (src/UserDAO.java vs dao/UserDAO.java)
- ProjectDAO (src/ProjectDAO.java vs dao/ProjectDAO.java)
- Certificate, CertificateDAO
- Notification, NotificationDAO

**Usage Pattern:**
- `view/` package classes use qualified imports (dao.UserDAO, model.User)
- Default package classes use unqualified references (UserDAO, User)

**Status:** ❌ DO NOT DELETE - Both versions are in use  
**Recommendation:** Consider consolidation project to merge into one set

---

## 📦 CATEGORY 3: MAIN ENTRY POINTS (DO NOT DELETE)

### ❌ KEEP - Entry Point Classes

#### SIMS2.java - Primary Entry Point
**Path:** `src/SIMS2.java`  
**Purpose:** Main entry point for older UI architecture  
**Launches:** LOGIN.java → AdminDashboard or StudentDashboard (default package versions)  
**Status:** ❌ KEEP - This is a main entry point

---

#### UgandaProjectsApp.java - Alternative Entry Point
**Path:** `src/UgandaProjectsApp.java`  
**Purpose:** Main entry point for newer UI architecture  
**Launches:** view/LoginView → view/AdminDashboard or view/StudentDashboard  
**Status:** ❌ KEEP - This is a main entry point  
**Note:** Uses view package with better architecture

---

## 🖼️ CATEGORY 4: RESOURCE FILES

### In Use - Do Not Delete

#### 1. 1757179654323-removebg-preview.png ✅ IN USE
**Paths:** 
- `src/1757179654323-removebg-preview.png`
- `src/icons/1757179654323-removebg-preview.png` (duplicate)

**Used By:** 
- `LOGIN.java` (2 references - lines 37, 46)

**Status:** ❌ KEEP - Image is used in login form  
**Note:** Two copies exist - one duplicate can be removed after fixing path in LOGIN.java

---

### Generated Files - Optional

#### 2. HitTable.pdf ⚠️ GENERATED FILE
**Path:** `HitTable.pdf` (project root)  
**Generated By:** `CellHeights.java` test program  
**Purpose:** Test output from iText library demonstration  
**Status:** Safe to DELETE - can be regenerated by running CellHeights.java  
**Recommendation:** DELETE if CellHeights.java is deleted

---

### Unused Resources

#### 3. resources/ directory ✅ EMPTY
**Path:** `resources/` and `resources/icons/`  
**Status:** Empty directories  
**Recommendation:** Can delete empty directories or keep for future use

---

#### 4. uploads/ directory ⚠️ USER DATA
**Path:** `uploads/2_1761664046122.md`  
**Content:** User-uploaded file (11,723 bytes)  
**Status:** User data - DO NOT DELETE automatically  
**Recommendation:** User should decide based on whether this is test data

---

## 📚 CATEGORY 5: JAR LIBRARIES - All In Use

### ✅ All Libraries Are Used - Keep All

#### iText PDF Library (IN USE) ✅
**Files:**
- `lib/itextpdf-5.5.5.jar` ✅ USED
- `lib/itext-pdfa-5.5.5.jar` ✅ USED
- `lib/itext-xtra-5.5.5.jar` ✅ USED
- `lib/itextpdf-5.5.5-sources.jar` (source)
- `lib/itextpdf-5.5.5-javadoc.jar` (docs)
- `lib/itext-pdfa-5.5.5-sources.jar` (source)
- `lib/itext-pdfa-5.5.5-javadoc.jar` (docs)
- `lib/itext-xtra-5.5.5-sources.jar` (source)
- `lib/itext-xtra-5.5.5-javadoc.jar` (docs)

**Used By:**
- `CellHeights.java` (7 imports from com.itextpdf)
- `report/ReportGenerator.java` (2 imports)

**Status:** ❌ KEEP ALL  
**Note:** Source/Javadoc JARs are optional for development

---

#### MySQL Connector (IN USE) ✅
**File:** `lib/mysql-connector-j-9.4.0.jar`  
**Used By:** All DAO classes (21 files use java.sql)
- Database connection via DriverManager
- Class.forName("com.mysql.cj.jdbc.Driver")

**Status:** ❌ KEEP - Essential for database connectivity

---

#### CopyLibs (BUILD TOOL) ✅
**File:** `lib/CopyLibs/`  
**Purpose:** NetBeans build tool for copying libraries  
**Status:** ❌ KEEP - Required for NetBeans builds

---

## 📄 CATEGORY 6: MARKDOWN DOCUMENTATION

### Documentation Files (User Decision)

**Generated Reports (13 files):**
- DEPLOYMENT_GUIDE.md
- FINAL_VALIDATION_SUMMARY.md ⭐ (Just created - comprehensive)
- FORM_FILES_GENERATED.md
- FORM_GENERATION_GUIDE.md ⭐ (Just created)
- PROJECT_SUMMARY.md
- QUICK_START.md
- README.md
- README_NEW.md
- READ_ME_FIRST.md ⭐ (Just created)
- REFACTORING_SUMMARY.md
- TEST_CREDENTIALS.md
- VALIDATION_REPORT.md ⭐ (Just created)
- SAFE_TO_DELETE_REPORT.md ⭐ (This file)

**Recommendation:** Keep documentation, especially the recent validation reports  
**Optional:** Archive older duplicate READMEs if you have README.md and README_NEW.md

---

## 🎯 SUMMARY & RECOMMENDATIONS

### Definitely Safe to Delete (After Verification)

1. ✅ **NewClass.java** - Empty placeholder
2. ⚠️ **Admin2.java** - Unused test form (verify first)
3. ⚠️ **Design.java** - Empty test form (verify first)
4. ⚠️ **Project_Upload.java** - Superseded by ProjectUploadPanel (verify first)
5. ⚠️ **CellHeights.java** - Test file (keep if you need the example)
6. ⚠️ **Certificates.java** - Superseded by CertificatesPanel (verify no dynamic loading)
7. ⚠️ **Notifications.java** - Superseded by NotificationsPanel (verify no dynamic loading)
8. ⚠️ **HitTable.pdf** - Generated file (can regenerate)

**Total Safe to Delete:** 5-8 Java files + 1 PDF

---

### DO NOT DELETE - Required Files

#### All Libraries
- ✅ All JAR files are used or needed

#### All Active Classes
- ❌ Both versions of AdminDashboard (both used by different entry points)
- ❌ Both versions of StudentDashboard (both used by different entry points)
- ❌ Both versions of Model/DAO classes (architectural duplication, both used)
- ❌ Both entry points (SIMS2.java and UgandaProjectsApp.java)
- ❌ All panel classes (*Panel.java)
- ❌ All DAO/Model classes in dao/ and model/ packages

#### Resources
- ❌ 1757179654323-removebg-preview.png (used in LOGIN.java)

---

## 📋 DELETION CHECKLIST

Before deleting any file:

- [ ] ✅ Full project backup created
- [ ] ✅ Git commit made (if using version control)
- [ ] ✅ Verified file not referenced in any .java file
- [ ] ✅ Verified file not referenced in .form files
- [ ] ✅ Verified file not loaded via reflection or Class.forName()
- [ ] ✅ Verified file not referenced in build.xml or project config
- [ ] ✅ Tested application after deletion
- [ ] ✅ Verified all functionality still works

---

## 🔧 RECOMMENDED CLEANUP ACTIONS

### Phase 1: Low-Risk Deletions
1. Delete **NewClass.java** (empty file)
2. Delete **HitTable.pdf** (generated file)
3. Delete duplicate image **if** you consolidate paths

### Phase 2: Test Forms (After Verification)
4. Verify and delete **Admin2.java** if not used
5. Verify and delete **Design.java** if not needed
6. Verify and delete **Project_Upload.java** if superseded
7. Verify and delete **CellHeights.java** if you don't need the test

### Phase 3: Superseded Forms (Careful Verification)
8. Verify **Certificates.java** not dynamically loaded, then delete
9. Verify **Notifications.java** not dynamically loaded, then delete

### Phase 4: Architecture Consolidation (Future Refactoring)
10. Choose one UI architecture (view/ package recommended)
11. Migrate all code to use selected architecture
12. Remove duplicate Model/DAO classes
13. Keep one entry point

---

## ⚠️ FINAL WARNINGS

1. 🔴 **This analysis is based on static code analysis**
   - Dynamic class loading (reflection) cannot be detected
   - Runtime classpath dependencies may exist
   - Configuration files may reference classes

2. 🔴 **Test thoroughly after any deletion**
   - Run all main entry points
   - Test all UI forms
   - Verify database operations
   - Check PDF generation if applicable

3. 🔴 **Keep backups**
   - Use version control (git)
   - Create archive before deletion
   - Document what you deleted

4. 🔴 **When in doubt, DON'T DELETE**
   - Archive instead of delete
   - Move to backup directory
   - Mark as deprecated first

---

## 📊 RISK ASSESSMENT

| File | Delete Risk | Confidence | Recommendation |
|------|-------------|------------|----------------|
| NewClass.java | ⭐ Very Low | 99% | DELETE |
| HitTable.pdf | ⭐ Very Low | 95% | DELETE |
| Admin2.java | ⭐⭐ Low | 85% | Verify then DELETE |
| Design.java | ⭐⭐ Low | 85% | Verify then DELETE |
| Project_Upload.java | ⭐⭐ Low | 80% | Verify then DELETE |
| CellHeights.java | ⭐⭐ Low | 75% | ARCHIVE or keep |
| Certificates.java | ⭐⭐⭐ Medium | 70% | Verify carefully |
| Notifications.java | ⭐⭐⭐ Medium | 70% | Verify carefully |

---

## 📞 CONCLUSION

**Files Safe to Delete:** 5-8 (after verification)  
**Files to Keep:** 43+ (all essential code)  
**Potential Space Savings:** ~50KB of Java code  
**Effort Required:** Low to Medium  
**Risk Level:** Low (if checklist followed)

The project is well-structured with minimal truly unused code. The main "clutter" is architectural duplication (two parallel UI implementations) rather than dead code. Consider a refactoring project to consolidate rather than just deleting.

---

**Report Generated:** October 29, 2025  
**Analysis Method:** Static code analysis + grep search  
**Confidence Level:** High for listed unused files  
**Recommendation:** Proceed with caution, verify thoroughly  

**END OF REPORT**
