Unicode true
Name "词爪 WordClaw"
OutFile "..\dist\WordClaw-Setup.exe"
InstallDir "$LOCALAPPDATA\Programs\WordClaw"
RequestExecutionLevel user
Icon "icon.ico"
UninstallIcon "icon.ico"
Page directory
Page instfiles
UninstPage uninstConfirm
UninstPage instfiles
LoadLanguageFile "${NSISDIR}\Contrib\Language files\SimpChinese.nlf"
Section
 SetShellVarContext current
 SetOutPath "$INSTDIR"
 File "..\index.html"
 File "icon.ico"
 File "..\manifest.webmanifest"
 SetOutPath "$INSTDIR\icons"
 File "..\icons\*.png"
 SetOutPath "$INSTDIR"
 WriteUninstaller "$INSTDIR\uninstall.exe"
 CreateDirectory "$SMPROGRAMS\WordClaw"
 ReadRegStr $0 HKLM "Software\Microsoft\Windows\CurrentVersion\App Paths\msedge.exe" ""
 IfFileExists "$0" edge fallback
 edge:
 CreateShortcut "$DESKTOP\词爪.lnk" "$0" '--app="file:///$INSTDIR\index.html"' "$INSTDIR\icon.ico"
 Goto done
 fallback:
 CreateShortcut "$DESKTOP\词爪.lnk" "$INSTDIR\index.html" "" "$INSTDIR\icon.ico"
 done:
 CopyFiles /SILENT "$DESKTOP\词爪.lnk" "$SMPROGRAMS\WordClaw"
 CreateShortcut "$SMPROGRAMS\WordClaw\卸载 词爪.lnk" "$INSTDIR\uninstall.exe"
 WriteRegStr HKCU "Software\Microsoft\Windows\CurrentVersion\Uninstall\WordClaw" "DisplayName" "词爪 WordClaw"
 WriteRegStr HKCU "Software\Microsoft\Windows\CurrentVersion\Uninstall\WordClaw" "DisplayIcon" "$INSTDIR\icon.ico"
 WriteRegStr HKCU "Software\Microsoft\Windows\CurrentVersion\Uninstall\WordClaw" "UninstallString" '"$INSTDIR\uninstall.exe"'
SectionEnd
Section "Uninstall"
 SetShellVarContext current
 Delete "$DESKTOP\词爪.lnk"
 Delete "$SMPROGRAMS\WordClaw\词爪.lnk"
 Delete "$SMPROGRAMS\WordClaw\卸载 词爪.lnk"
 RMDir "$SMPROGRAMS\WordClaw"
 Delete "$INSTDIR\icons\180.png"
 Delete "$INSTDIR\icons\192.png"
 Delete "$INSTDIR\icons\512.png"
 RMDir "$INSTDIR\icons"
 Delete "$INSTDIR\index.html"
 Delete "$INSTDIR\manifest.webmanifest"
 Delete "$INSTDIR\icon.ico"
 Delete "$INSTDIR\uninstall.exe"
 RMDir "$INSTDIR"
 DeleteRegKey HKCU "Software\Microsoft\Windows\CurrentVersion\Uninstall\WordClaw"
SectionEnd
