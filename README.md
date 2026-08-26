Título: Laboratorio2 - kotlin

Estudiante: Leonardo Favio Ronda Vidalon

Descripción: Esta actividad, tiene como finalidad, crear un carrito de compras mediante consola, en este se emplearon fun, variables val y var, bucles y listas mutables.

Capturas de pantalla del carrito:

<img width="732" height="724" alt="image" src="https://github.com/user-attachments/assets/b1e775a3-7783-43a7-afa8-1211dec10e53" />


Preguntas planteadas

1. ¿por qué nombre y precio son val pero cantidad es var?
   Esto se debe a que el nombre del producto y precio están establecidos de manera "fija" durante el proceso de compra o transacción, por ello se usa val para que no puedan reasignar es como si se bloqueara a las variables la opción de modificar su valor , en cambio la cantidad es var debido a que este esta en constante cambio debido a la demanda y consumo del producto, por ello la variable debe poder permitir reasignarse desde sobre escritura hasta mecanismos basados en bucles.
   
3. ¿Qué pasaría si intentas cambiar el precio después de crear el producto?
   Kotlin indicaría un error debido a que solo var permite cambiar el valor de la variable, en cambio val es una variable que no puede modificarse su valor simplemente con sobreescritura.
