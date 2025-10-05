function validarLogin(){    
    let nombreUsuario = document.getElementById('icon_user').value
    let password = document.getElementById('icon_pass').value

    console.log(nombreUsuario);
    console.log(password);

    let data = {'nombreUsuario': nombreUsuario, 'password': password}
    console.log(data);

    let request = sendRequest('loginclient', 'POST', data)
    request.onload = function(){

        let data1 = request.response;
        console.log(data1);

        if(data1==1){
            alert('Login Exitoso');
            window.location.href="../menu.html"; 
        }else{
            alert('Alerta: Usuario o Contraseña Incorrecta');
        }
    }
    request.onerror = function(){
        alert('Error al recuperar los datos.');
    }       
}