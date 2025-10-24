@echo off
echo ==============================
echo Instalando Angular CLI v8...
echo ==============================
START /D "../../../../" /I /WAIT cmd /C "npm install -g @angular/cli@8"

echo ==============================
echo Creando proyecto Angular...
echo ==============================
START /D "../../../../" /I /WAIT cmd /C "ng new TalentManager-ui --defaults"


echo ==============================
echo Agregando Angular Material v8...
echo ==============================
START /D "../../../../TalentManager-ui" /I /WAIT cmd /C "ng add @angular/material@8 --defaults --theme=indigo-pink --global-styles --animations"

echo ==============================
echo Instalando dependencias adicionales...
echo ==============================
START /D "../../../../TalentManager-ui" /I /WAIT cmd /C "npm install rxjs-compat@^6.3.3 bootstrap@^4.0.0 ngx-toastr@^10.0.0 --save"
START /D "../../../../TalentManager-ui" /I /WAIT cmd /C "ng add ngx-bootstrap@6.2.0"
START /D "../../../../TalentManager-ui" /I /WAIT cmd /C "npm install @ng-bootstrap/ng-bootstrap@4.2.1 @ngx-translate/http-loader@4.0.0 @ngx-translate/core@12.1.2 @besysoft/ng-ui-utils@3.7.0 @besysoft/ng-besy-nav-bar@1.4.9"
START /D "../../../../TalentManager-ui" /I /WAIT cmd /C "npm install bootstrap@4.3.1 core-js@2.6.9 devextreme@17.2.13 devextreme-angular@17.2.13 file-saver@2.0.2 font-awesome@4.7.0 mydatepicker@2.6.6 ngx-pagination@3.0.0 ngx-toastr@10.0.2 rxjs@6.3.3 rxjs-compat@6.3.3 stream@0.0.2 tslib@1.10.0 zone.js@~0.9.1"
START /D "../../../../TalentManager-ui" /I /WAIT cmd /C "npm install @besysoft/ng-besy-entities-viewer@3.10.2 ngx-quill@5.2.0 quill@1.3.6 jwt-decode@4.0.0"

echo ==============================
echo Proyecto configurado con éxito.
echo Recuerde: Es necesario agregar manualmente cada librería requerida al módulo correspondiente en su proyecto. Este script no realiza esa configuración automáticamente.
echo ==============================
pause
