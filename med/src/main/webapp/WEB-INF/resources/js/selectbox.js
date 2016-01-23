$(document).ready(function() {
    console.log('dfsd');
    $('.selectbox .sb-current').click(function() {
        console.log('sb-current');
        var items = $(this).parent().children('.sb-items');
        if (items.hasClass('sb-close')) {
            items.removeClass('sb-close');
        } else {
            items.addClass('sb-close');
        }
    });
    
    $('.selectbox .sb-submenu').click(function() {
        console.log('sb-submenu');
        if ($(this).hasClass('sb-close')) {
            $(this).addClass('sb-open').removeClass('sb-close');
        } else {
            $(this).addClass('sb-close').removeClass('sb-open');
        }
    });
    
    $('.sb-submenu-items').click(function(e) {
    	console.log('sb-submenu-items');
        e.stopPropagation();
    });
    
    $('.sb-submenu-item').click(function(e) {
    	console.log('sb-submenu-item');
        e.stopPropagation();
        var text1 = $(this).closest('.sb-submenu').clone().children().remove().end().text().trim();
        var text2 = $(this).text().trim();
        var value = $(this).data('value');
        var title = text1 + ', ' + text2;

        var sb = $(this).closest('.selectbox');

        $(sb).find('.sb-current').text(title);
        $(sb).find('input').val(value);
        $(sb).find('.sb-items').addClass("sb-close");
    });

    $('.sb-item').click(function() {
    	console.log('sb-item');
        var value = $(this).data('value');
        var title = $(this).text();
        
        var sb = $(this).closest('.selectbox');
        
        $(sb).find('.sb-current').text(title);
        $(sb).find('input').val(value);
        $(sb).find('.sb-items').addClass("sb-close");
    });

    $(document).on('click', function (e) {
        if ($(e.target).closest(".selectbox").length === 0) {
            $(".selectbox .sb-items").addClass('sb-close');
        }
    });

    $.each($('.selectbox'), function(key, el) {
        var value = $(el).find('input').val();
        if (value != '') {
            $(el).find('.sb-item[data-value="' + value + '"], .sb-submenu-item[data-value="' + value + '"]').first().click();
        }
    });
});
