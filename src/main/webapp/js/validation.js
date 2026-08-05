function validateName()
{
	let nameTextBox = document.getElementById("n");
	let textBoxValue = nameTextBox.value;

	let flag = true;

	let span = document.getElementById("nmsg");

	for(let i = 0; i < textBoxValue.length; i++)
	{
		let ch = textBoxValue.at(i);

		if(!((ch >= "A" && ch <= "Z") || (ch >= "a" && ch <= "z")))
		{
			flag = false;
			break;
		}
	}

	if(flag)
	{
		span.innerHTML = "Valid Name";
		span.style.color = "green";
	}
	else
	{
		span.innerHTML = "Invalid Name";
		span.style.color = "red";
	}
}

function validateEmail()
{
	let emailTextBox = document.getElementById("e");

	let emailValue = emailTextBox.value;

	let index = emailValue.indexOf("@");

	let lastIndex = emailValue.lastIndexOf("@");

	let span = document.getElementById("emsg");

	if(index <= 0 || index != lastIndex)
	{
		span.innerHTML = "Invalid Email";
		span.style.color = "red";
	}
	else
	{
		let str = emailValue.substring(index + 1);

		if(str.indexOf(".") != str.lastIndexOf("."))
		{
			span.innerHTML = "Invalid Email";
			span.style.color = "red";
		}
		else
		{
			if(str.endsWith(".com"))
			{
				span.innerHTML = "Valid Email";
				span.style.color = "green";
			}
			else
			{
				span.innerHTML = "Invalid Email";
				span.style.color = "red";
			}
		}
	}
}
function validateContact()
{
	let contactTextBox = document.getElementById("c");

	let contactValue = contactTextBox.value;

	let span = document.getElementById("cmsg");

	let flag = true;

	for(let i = 0; i < contactValue.length; i++)
	{
		let ch = contactValue.at(i);

		if(!(ch >= "0" && ch <= "9"))
		{
			flag = false;
			break;
		}
	}

	if(flag && contactValue.length == 10)
	{
		span.innerHTML = "Valid Contact";
		span.style.color = "green";
	}
	else
	{
		span.innerHTML = "Invalid Contact";
		span.style.color = "red";
	}
}
function validatePassword()
{
	let passwordTextBox = document.getElementById("p");

	let passwordValue = passwordTextBox.value;

	let span = document.getElementById("pmsg");

	// minimum 8 characters
	if(passwordValue.length < 8)
	{
		span.innerHTML = "Password must contain 8 characters";
		span.style.color = "red";
	}
	else
	{
		let hasUpper = false;
		let hasLower = false;
		let hasDigit = false;

		for(let i = 0; i < passwordValue.length; i++)
		{
			let ch = passwordValue.at(i);

			if(ch >= "A" && ch <= "Z")
			{
				hasUpper = true;
			}
			else if(ch >= "a" && ch <= "z")
			{
				hasLower = true;
			}
			else if(ch >= "0" && ch <= "9")
			{
				hasDigit = true;
			}
		}

		if(hasUpper && hasLower && hasDigit)
		{
			span.innerHTML = "Strong Password";
			span.style.color = "green";
		}
		else
		{
			span.innerHTML = "Use Uppercase, Lowercase and Number";
			span.style.color = "red";
		}
	}
}