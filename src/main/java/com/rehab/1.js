let eles = document.getElementsByClassName('ms-TooltipHost');
for (let i = 0; i <eles.length; i++) {
    let email = eles[i].children[0].innerHTML
    if (email && email.includes('@')) {
        console.log(email)
    }
}



 Grace.Zheng@beetech.com
 Chuan.Wang@beetech.com
 Yang.Liu@beetech.com
 lucy.zhao@beetech.com
 kimmy.jin@beetech.com
 thea.wang@beetech.com
