
export const isNotNull = (e) => {
	let typeofE = typeof e;
	if (typeofE == "string") {
		return e != null && e != undefined && e != '';
	} else {
		return e != null && e != undefined;
	}
}
export const isNull = (e) => {
	return e == null || e == undefined || e == "" || e == "undefined";
}

export const checkFileIsImg = (file, that) => {
	let raw = file.raw;
	let isImage = raw.type.startsWith('image/')
	if (!isImage) {
		if (isNotNull(that)) {
			that.$modal.msgError(`不支持的文件：` + raw.name);
		}
	}
	return isImage
}

export const initFileForm = (formMes, formFile) => {
	let formData = new FormData();
	const formDatakeys = Object.keys(formMes);
	for (let i = 0; i < formDatakeys.length; i++) {
		const key = formDatakeys[i];
		let mes = formMes[key];
		if (Array.isArray(mes)) {
			for (let j = 0; j < mes.length; j++) {
				formData.append(key, mes[j]);
			}
		} else {
			if (mes == null) {
				mes = "";
			}
			formData.append(key, mes);
		}
	}
	const filekeys = Object.keys(formFile);
	for (let i = 0; i < filekeys.length; i++) {
		const key = filekeys[i];
		let mes = formFile[key];
		if (mes == null && mes == undefined) {
			continue;
		}
		if (Array.isArray(mes)) {
			// 数组
			mes.forEach(a => {
				formData.append(key, a);
			})
		} else {
			formData.append(key, mes);
		}
	}
	return formData;
}